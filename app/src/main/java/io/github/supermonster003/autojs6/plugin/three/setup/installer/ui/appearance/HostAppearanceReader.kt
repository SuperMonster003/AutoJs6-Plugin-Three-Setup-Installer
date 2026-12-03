package io.github.supermonster003.autojs6.plugin.three.setup.installer.ui.appearance

import android.content.Context
import android.content.res.Configuration
import android.net.Uri
import android.os.Bundle
import android.os.LocaleList
import org.autojs.plugin.common.api.AutoJs6HostSettingsContract as C
import java.util.Locale
import java.util.concurrent.Executors

internal fun HostAppearance.configure(configuration: Configuration): Configuration = Configuration(configuration).apply {
    val locale = Locale.forLanguageTag(language)
    setLocales(LocaleList(locale))
    setLayoutDirection(locale)
    uiMode = (uiMode and Configuration.UI_MODE_NIGHT_MASK.inv()) or
        if (dark) Configuration.UI_MODE_NIGHT_YES else Configuration.UI_MODE_NIGHT_NO
}

internal fun HostAppearance.wrap(context: Context): Context = context.createConfigurationContext(configure(context.resources.configuration))

/** The official Provider is the only source of host appearance. Missing access is a normal fallback. */
internal object HostAppearanceReader {
    /** The file of the stored copy and its keys. */
    internal const val FILE = "host-appearance"
    private const val KEY_LANGUAGE = "language"
    private const val KEY_DARK = "dark"
    private const val KEY_PRIMARY = "primary"
    private const val KEY_ACCENT = "accent"
    private const val KEY_FOLLOWS_SYSTEM = "followsSystem"
    private const val OPAQUE = -0x1000000
    @Volatile private var last: HostAppearance? = null
    @Volatile private var loaded = false
    val worker = Executors.newSingleThreadExecutor { task -> Thread(task, "installer-host-appearance").apply { isDaemon = true } }

    /**
     * The last host appearance this process read, else the copy an earlier process stored; null when the host was not
     * readable at the last read. Every resume reads the host again off the main thread and applies the result in place
     * when it differs, so a value of any age is only the first guess and it never expires. An expiring value (30
     * seconds before 1.2.4) fell back to the system language and night mode: a screen resumed later than that, after an
     * appearance change in the settings or at a cold start, first showed the system appearance and then the host
     * appearance, a flash where the system and AutoJs6 differ (3-Paper PDF E4 A19). Installation notifications posted
     * by a task in the background resolve their language here too, so they also switched to the system language once
     * the value expired. Synchronized because those notifications call it off the main thread.
     */
    @Synchronized
    fun cached(context: Context): HostAppearance? {
        if (!loaded) {
            last = runCatching { fromStored(prefs(context).all)?.atProcessStart() }.getOrNull()
            loaded = true
        }
        return last
    }

    /** Called only after a still-resumed Activity accepts the refresh, including a missing host; stored for the next process. */
    @Synchronized
    fun accept(context: Context, value: HostAppearance?) {
        val changed = !loaded || value != last
        last = value
        loaded = true
        if (changed) {
            val editor = prefs(context).edit().clear()
            if (value != null) {
                editor.putString(KEY_LANGUAGE, value.language).putBoolean(KEY_DARK, value.dark)
                    .putInt(KEY_PRIMARY, value.primary).putInt(KEY_ACCENT, value.accent)
                    .putBoolean(KEY_FOLLOWS_SYSTEM, value.followsSystem)
            }
            editor.apply()
        }
    }

    /**
     * The stored copy, or null when a part is missing or malformed; a copy stored before the policy was kept does not
     * follow the system.
     */
    internal fun fromStored(values: Map<String, *>): HostAppearance? {
        val language = (values[KEY_LANGUAGE] as? String)?.takeIf(::validLanguage) ?: return null
        val dark = values[KEY_DARK] as? Boolean ?: return null
        val primary = values[KEY_PRIMARY] as? Int ?: return null
        val accent = values[KEY_ACCENT] as? Int ?: return null
        val followsSystem = values[KEY_FOLLOWS_SYSTEM] as? Boolean ?: false
        return HostAppearance(language, dark, primary or OPAQUE, accent or OPAQUE, followsSystem)
    }

    private fun prefs(context: Context) = context.applicationContext.getSharedPreferences(FILE, Context.MODE_PRIVATE)

    /** A well-formed language tag; forLanguageTag alone silently truncates malformed subtags. */
    private fun validLanguage(language: String): Boolean = runCatching {
        language.length in 2..80 && language.matches(Regex("[A-Za-z0-9]+(?:-[A-Za-z0-9]+)*")) &&
            Locale.Builder().setLanguageTag(language).build().language.isNotEmpty()
    }.getOrDefault(false)

    /** The source of [read]; device tests replace it to stand for an AutoJs6 that follows the system or does not answer. */
    @Volatile internal var reader: (Context) -> HostAppearance? = ::readHost

    /** Must run on [worker]; keeps no Activity reference, and closes the unstable client. */
    fun read(context: Context): HostAppearance? = reader(context)

    private fun readHost(context: Context): HostAppearance? = runCatching {
        context.applicationContext.contentResolver.acquireUnstableContentProviderClient(Uri.parse(C.CONTENT_URI))?.use { provider ->
            provider.call(C.METHOD_GET_SETTINGS, null, null)?.let(::decode)
        }
    }.getOrNull()

    @Suppress("DEPRECATION")
    fun decode(value: Bundle): HostAppearance? = runCatching {
        require(!value.hasFileDescriptors())
        require(value.get(C.KEY_PROTOCOL_VERSION) is Int && value.getInt(C.KEY_PROTOCOL_VERSION) == C.PROTOCOL_VERSION)
        require(value.getString(C.KEY_HOST_PACKAGE_NAME) == C.HOST_PACKAGE_NAME)
        require(value.get(C.KEY_DARK_MODE_ACTIVE) is Boolean)
        require(value.get(C.KEY_THEME_COLOR_PRIMARY) is Int && value.get(C.KEY_THEME_COLOR_ACCENT) is Int)
        val language = requireNotNull(value.getString(C.KEY_RESOLVED_LANGUAGE_TAG))
        require(validLanguage(language))
        HostAppearance(language, value.getBoolean(C.KEY_DARK_MODE_ACTIVE),
            value.getInt(C.KEY_THEME_COLOR_PRIMARY) or -0x1000000, value.getInt(C.KEY_THEME_COLOR_ACCENT) or -0x1000000,
            value.getString(C.KEY_DARK_MODE_POLICY) == C.DARK_MODE_FOLLOW_SYSTEM)
    }.getOrNull()
}
