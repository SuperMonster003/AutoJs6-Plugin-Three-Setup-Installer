******

### Release History

******

# v1.2.4

###### 2026/12/04

* `Fix` Issue where, with the appearance following AutoJs6 and a system language or dark mode different from AutoJs6, the screens sometimes showed the system language and dark mode for a moment (such as a black flash) when a screen of the plugin opened or was returned to, or after the appearance changed in the settings; notifications posted while an installation ran in the background could also switch to the system language
* `Fix` When the plugin appearance differs from the system (for example a light system with the plugin following a dark AutoJs6), the splash screen of a cold start was drawn in the system's night mode and then jumped to the plugin's. The plugin now tells the system its appearance, so on Android 12 and later, from the second start after installation, the splash screen uses it right away (on Android 11 and earlier the splash screen still follows the system). When AutoJs6's night mode is set to follow the system, the splash screen also changes with the system after it switches between light and dark, instead of keeping the night mode from before the switch
* `Improvement` Links on the release history page now show as link text that opens in the browser when tapped, instead of their raw markup
* `Improvement` Updated the links to autojs6.com to their GitHub addresses (the domain expires in March 2027)

# v1.2.3

###### 2026/11/20

* `Fix` Installations that had actually succeeded were shown as cancelled when the app that requested them was replaced during the installation (for example AutoJs6 updating itself), or when a system installer such as the one on ColorOS completed the installation its own way; the result now follows the installed app's version and signature
* `Improvement` The release history page now expands and collapses by version: a collapsed version shows its date and the number of entries per category, an expanded one names each category once; all versions can be expanded or collapsed at once, and the newest one opens expanded; the page is titled "Release history" (formerly "Version history") with the plugin name as the subtitle, and its entries in the settings, on the About page and in the update dialog are renamed to match
* `Improvement` Rewrote the instructions shown in Plugin Center in five parts: getting started, main features, using it in scripts, requirements and FAQ
* `Dependency` Added Jetpack Compose BOM 2026.09.00 (release history page)
* `Dependency` Upgraded shared build plugins version 1.9.0 -> 1.9.7

# v1.2.2

###### 2026/11/14

* `Fix` Shizuku/Root installations no longer default to a local-file source that can restrict accessibility settings on Android 13+; explicit package source choices are preserved
* `Fix` Misleading text after successfully installing or updating an application without a launchable interface could be mistaken for an installation failure
* `Improvement` Redesigned installation dialog: application details appear in an aligned table (version, size, SDK and signature comparison) labeled as a new install, update, reinstall or downgrade; APK components, permissions and rarely used options are folded by default; text has more line spacing and separation
* `Improvement` With the Automatic authorization method, the installation dialog and the installation result show the method actually used (for example Shizuku or system confirmation)

# v1.2.1

###### 2026/10/17

* `Fix` Complete missing translations in update settings
* `Fix` In the Arabic interface, 3-Setup Installer no longer appears reversed as Setup Installer-3
* `Improvement` Plugin Center icons use the sizes, positions, light and dark artwork, and circular backgrounds adjusted in Icon Studio, retaining reproducible sources and parameters
* `Improvement` Android App info icons share Icon Studio artwork and light/dark backgrounds while preserving transparent Plugin Center artwork and existing launcher choices

# v1.2.0

###### 2026/10/02

* `Feature` Advanced installation options: `grantAllRequestedPermissions`, `requestUpdateOwnership`, `dexopt` (`none`/`verify`/`speed-profile`/`speed`), `installReason` and `packageSource`. Unsupported platforms or authorizers reject requests instead of silently ignoring them. `none` adds no manual compilation and does not disable Android compilation.
* `Feature` Signature checks and local exact package-name/SharedUID blacklists apply to every entry point, using `BLOCKED_BY_POLICY`. Only a real dialog can allow a mismatch/unknown signature once for that item; Android still validates it. Silent/notification modes cannot grant this exception, and a blacklist cannot be overridden. Permission preview describes declarations in the selected APK splits, not granted permissions.
* `Feature` Source profiles can be named, enabled, edited and reordered in settings. The first enabled profile matching both origin and actual package-name prefix applies; profiles never stack, and any origin includes Home. A profile supplies partial defaults for 12 per-app options. Explicit requests take precedence, and the real confirmation page can make final changes.
* `Improvement` Advanced script options require AutoJs6 build 5308+ and negotiated V3 with `advanced-install-options`. Without profile overrides, omission preserves existing behavior; explicit `false`/`none` still requires support. The roadmap records official release and device acceptance status.
* `Improvement` Successful results may report observed `updateOwner` and `dexopt`. Null means Android returned no owner to the current calling identity, possibly due to visibility filtering; it does not prove global absence. A failed read omits the field and adds notes. DexOpt states are accepted/failed/cancelled/timeout/unavailable/unknown; accepted includes a system skip and does not prove compilation ran. Failure of this extra step preserves confirmed installation success.
* `Improvement` Permission-grant requests and non-none DexOpt require Shizuku/Root; verify needs API 26+. Install reason needs API 26+, package source API 33+, and requesting update ownership API 34+. Ownership can start only on initial installation; updates or an existing package in another user may be ignored. False does not revoke an existing owner.
* `Improvement` The grant option requests permissions the system can grant, including supported installer-changeable app-ops such as USE_FULL_SCREEN_INTENT on Android 14. It does not guarantee every declared permission or grant accessibility, overlays or arbitrary signature permissions. Restricted/system-fixed/policy-fixed constraints remain, without an extra restricted-permission allowlist flag.
* `Improvement` none/Dhizuku can inspect installed signatures only in the current user; Shizuku/Root query globally. With nonempty SharedUID rules, uncertainty about a package in another user is blocked without an exception.
* `Improvement` Host UI and script profiles require AutoJs6 5312+ and the V3 `source-profiles` feature. Older or non-negotiated requests retain their behavior. Omitted fields may inherit defaults; explicit `false`/`auto`/`current`/`none` override them. Only `installer`, `installReason` and `packageSource` accept null resets; the latter two still require advanced-option support. `interaction`, `timeout` and `continueOnError` remain session-wide and are excluded from profiles.
* `Improvement` Profiles and automatic authorizer ordering are frozen when processing starts; settings edits cannot change that task or later batch items. A confirmed retry retains the complete confirmed options; an unconfirmed retry reads entry defaults and profiles again. Every retry rechecks sources and signatures without reusing a one-time policy exception. Profiles cannot bypass signatures, blacklists, authorization or Android limits.
* `Improvement` After profile negotiation, successful items report `sourceDeleteRequested` as the effective request, not proof of deletion. Explicit host `deleteSource: false` vetoes cleanup; missing or mistyped decisions retain files with notes. The host waits for batch results and retains files or proven aliases shared with failed, unprocessed or retained items. Local external entries also retain repeated batch URIs/normalized paths. `sourceDeleted` reports actual cleanup; the host never deletes content URIs.
* `Improvement` Consistent visual sizing for launcher and Plugin Center icons, with transparent backgrounds and neutral black, white or grayscale artwork
* `Dependency` Upgrade installer-api.aar to contract V3 (MPL 2.0), retaining V1/V2 and all eleven AIDL transactions; advanced script options require host build 5308+. The same V3 contract adds the optional source-profiles feature and profile fields from host 5312, with all eleven AIDL transactions unchanged
* `Dependency` Upgrade the shared package archive parser (MPL 2.0) to verify the actual manifest root and sharedUserId; ambiguous input is rejected. Read permission declarations from real Android-namespace elements, excluding comment and extension-namespace decoys and refusing conflicting compiled attributes.

# v1.1.0

###### 2026/10/02

* `Feature` `dhizuku`: requires Android 8.0 (API 26)+, an active Dhizuku device/profile owner and permission granted to this plugin. It operates in the current owner user, and installation attribution uses the real owner package. It does not grant shell/root downgrade, test-package, low-targetSdk bypass, other-user, arbitrary installer attribution or keep-data uninstall options. The plugin does not provision an owner.
* `Feature` The default-installer page distinguishes ordinary preferences and persistent policy. Ordinary preferences use Shizuku or Root and remain subject to ROM restrictions. Persistent policy is available through Dhizuku on API 26-33; API 34+ is rejected before mutation because the owner callback cannot be verified. Root uses a system-UID helper only in user 0 on supported devices. Competing persistent policies are not overwritten. `persistentConfigured` is a receipt of a previous successful configuration, not proof of the current system policy; passive observation reports only `preferred` or `none`.
* `Feature` `interaction: 'notification'` is an installation mode: notifications carry the initial confirmation, cancellation, progress and results without plugin installation dialogs. Android confirmation still requires a notification tap. Notification permission, the app's notifications and its installation channel must be enabled; otherwise the request fails with `NOTIFICATION_UNAVAILABLE`. Notification denial does not block the other interaction modes. Uninstallation does not accept `notification`.
* `Improvement` `none` uses Android confirmation. Fresh settings try usable `shizuku -> root -> dhizuku -> none` for `auto`; each method can be reordered or disabled. Existing saved three-method orders keep their relative order and enabled choices, with Dhizuku inserted before `none` but disabled. An explicit authorizer never falls back.
* `Improvement` Settings save authorizer order/enabled methods, installation options and notification preferences. Home/external installation defaults to `dialog`, with explicit `auto`, `silent` or `notification` choices available. Host UI installation actions use `dialog`; scripts retain explicit options and still default to `auto`. Changes are saved after confirmation.
* `Dependency` Add Dhizuku API 2.6.0 (MIT) for the device/profile-owner authorizer
* `Dependency` Upgrade `installer-api.aar` to contract V2 (MPL 2.0), retaining V1 negotiation and appending the persistent-default method; provenance and SHA-256 are in Third-Party Notices; AutoJs6 >= 6.8.0 (5307).

# v1.0.0

###### 2026/10/02

* `Hint` 1.0.0 documents the implemented installation, app-management and script features below. The official GitHub Release and plugin-center listing are still pending. Host integration requires AutoJs6 >= 6.8.0 (5299), and the `installer` script API requires build 5300 or later. Device coverage and remaining acceptance work are recorded in [ROADMAP.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Setup-Installer/blob/master/ROADMAP.md).
* `Feature` 3-Setup Installer installs, updates, inspects and uninstalls Android apps from its standalone home screen, AutoJs6 entries and scripts, or external package-opening and sharing requests. It supports Android confirmation and privileged operations through Shizuku or Root
* `Feature` Package formats: `.apk`, `.apks`, `.xapk`, `.apkm`, `.apkz` and ZIP archives that contain APKs; split packages are selected for the device; `.aab` files are recognized and described but not installed
* `Feature` Optional source deletion after successful installation is best effort. Downgrades, test packages, low target SDK bypass (Android 14+), installer attribution and other target users require Shizuku or Root and remain subject to Android restrictions
* `Feature` The `installer` script API (alias `$installer`) provides synchronous, `...Async` and session forms for single, batch and split installation, uninstallation, inspection, authorizer and user queries, and default-installer settings. Failures are `InstallerError` objects with stable `code` values (requires AutoJs6 >= 6.8.0 (5300)). Scripts default to `interaction: 'auto'` and install silently when privileges are available. Host UI installation actions use `dialog`. If Android requires confirmation, `auto` permits it and records this in `notes`. Choose `interaction: 'dialog'` for confirmation before installation. Explicit `silent` fails with `AUTHORIZER_REQUIRED` if privileges are unavailable or system confirmation is required
* `Feature` The standalone home shows Shizuku/Root availability and authorization, the current default installer, active tasks and recent installations. Choose multiple packages with the system document picker to install serially, continue after individual failures or cancel remaining items
* `Feature` Confirmation shows app details, old and new versions, signatures and selectable APK components. Progress supports cancellation; results show success actions or error details with copying. Batch installation shows each item separately
* `Feature` Foreground installation progress, cancellation and result notifications. Denying notification permission does not prevent installation
* `Feature` Open or share one or multiple installation packages, including APKS files shared by MT Manager. Multiple packages enter a serial queue. Failed external items can be retried while their URI and access remain available
* `Feature` Installed-app management searches by label or package name, sorts by name, installation time or update time, and can include system apps. Open an app or its system details, or review and confirm uninstallation. Shizuku or Root can uninstall without a further system prompt and optionally retain data; other cases use Android confirmation
* `Feature` The home status card and settings open the same default-installer page, with privileged set/clear actions and system-settings guidance when privileges are unavailable. OEM policies may prevent a change or require clearing the previous handler. Scripts retain `installer.isDefault`, `installer.setDefault` and `setDefaultAsync`; results reflect the device response
* `Feature` Settings save authorizer order/enabled methods, installation options and progress-notification preferences. Local home/external installation defaults to `dialog`; explicitly saved `auto` or `silent` choices take effect. Host/script requests retain their explicit options, and the script API still defaults to `auto`. Picker changes are saved only after confirmation
* `Feature` Appearance settings cover language, night mode, theme color and launcher icon. The first three follow AutoJs6 by default and support local overrides; host unavailability falls back to system language/night and the default color. Launcher icons offer light, dark, automatic and transparent modes; automatic follows the system, subject to launcher caching and masks
* `Feature` Private installation history retains up to 200 items, including package, label, old/new versions, outcome, time, origin (host/script/external/home), authorizer and failure details. Delete individual records or clear the history without uninstalling apps or deleting source files. After process death, unfinished items become cancelled and never resume automatically
* `Feature` About and the built-in release history are available from settings in ten languages. Manual update checks use the plugin's GitHub Releases API with a 12-hour interval, cached results and ignored-version management. Release pages open in the browser; updates are not downloaded or installed automatically
* `Feature` README, plugin-center instructions and changelog in 10 languages
* `Improvement` Seekable sources avoid a full cache copy, while streams are staged as needed. ZIP split packages are supported, AAB files support inspection only, and changed sources are rejected
* `Improvement` Deletion is attempted only after a successful installation. Sources are always retained if installation fails, is cancelled or times out. A deletion failure does not change a successful installation, and an external source provider may refuse deletion. For scripts, the host handles `deleteSource` for paths and `file://` sources, retaining `content://` sources. Check `sourceDeleted` and `notes`. In a batch, confirmed successful items still follow `deleteSource` even if another item fails or the remaining queue is cancelled
* `Improvement` Serialize concurrent installations of the same package across users and authorizers, retain cancellation and timeouts while waiting, and safely reclaim inactive staging directories after 24 hours
* `Improvement` Retry an interrupted privileged connection once while establishing it; never automatically repeat installation or uninstallation that has already started
* `Dependency` Add Shizuku API 13.1.5 (`dev.rikka.shizuku:api`, `dev.rikka.shizuku:provider`) for the Shizuku authorizer
* `Dependency` Add libsu 6.0.0 (`com.github.topjohnwu.libsu:core`, `service`) for the Root authorizer
* `Dependency` Add AndroidHiddenApiBypass 6.1 for the hidden package installer APIs used by the privileged service
* `Dependency` Add `common-plugin-api.aar` (AutoJs6 module `plugin-api/common-plugin-api`, host build 6.8.0 / 5298, MPL 2.0) as the shared plugin contract, hash-locked in `locks/host-api-aars.lock`
* `Dependency` Add `installer-api.aar` (AutoJs6, MPL 2.0) for the installation contract; artifact provenance and SHA-256 are listed in Third-Party Notices
* `Dependency` Add `package-archive-parser.aar` (AutoJs6, MPL 2.0) for APK and container inspection and split selection; artifact provenance and SHA-256 are listed in Third-Party Notices
