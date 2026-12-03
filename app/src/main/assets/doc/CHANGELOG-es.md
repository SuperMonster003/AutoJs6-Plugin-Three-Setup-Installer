******

### Historial de versiones

******

# v1.2.4

###### 2026/12/04

* `Corrección` Problema por el que, con la apariencia siguiendo a AutoJs6 y un idioma o modo oscuro del sistema distintos de los de AutoJs6, las pantallas se mostraban a veces un instante con el idioma y el modo oscuro del sistema (por ejemplo, un destello negro) al abrir una pantalla del plugin o volver a ella, o tras cambiar la apariencia en los ajustes; las notificaciones publicadas durante una instalación en segundo plano también podían pasar al idioma del sistema
* `Corrección` Cuando la apariencia del plugin no coincidía con la del sistema (por ejemplo, un sistema claro con el plugin siguiendo un AutoJs6 oscuro), la pantalla de inicio de un arranque en frío se mostraba primero con el modo del sistema y luego saltaba a la apariencia del plugin. Ahora el plugin comunica su apariencia al sistema, así que en Android 12 y posteriores, desde el segundo inicio después de instalarlo, la pantalla de inicio la usa desde el principio (en Android 11 y anteriores la pantalla de inicio sigue al sistema). Cuando el modo nocturno de AutoJs6 está configurado para seguir al sistema, la pantalla de inicio también cambia con el sistema cuando este pasa entre claro y oscuro, en lugar de conservar el modo anterior al cambio
* `Mejora` Los enlaces de la página Historial de versiones ahora se muestran como texto de enlace que se abre en el navegador al tocarlo, en lugar de su marcado original
* `Mejora` Se reemplazaron los enlaces a autojs6.com por sus direcciones en GitHub (el dominio caduca en marzo de 2027)

# v1.2.3

###### 2026/11/20

* `Corrección` Instalaciones completadas correctamente se mostraban como canceladas cuando la aplicación que solicitó la instalación se reemplazaba durante ella (por ejemplo, AutoJs6 al actualizarse a sí mismo) o cuando un instalador del sistema como el de ColorOS completaba la instalación a su manera; ahora el resultado se basa en la versión y la firma de la aplicación instalada
* `Mejora` La página Historial de versiones ahora se expande y contrae por versión: una versión contraída muestra su fecha y el número de entradas por categoría, una expandida nombra cada categoría una sola vez; todas las versiones se pueden expandir o contraer a la vez y la más reciente se abre expandida; la página lleva el nombre del plugin como subtítulo
* `Mejora` Las instrucciones del Centro de plugins se reescribieron en cinco partes: primeros pasos, funciones principales, uso en scripts, requisitos y preguntas frecuentes
* `Dependencia` Añadir Jetpack Compose BOM 2026.09.00 (página Historial de versiones)
* `Dependencia` Actualizar los plugins de compilación compartidos versión 1.9.0 -> 1.9.7

# v1.2.2

###### 2026/11/14

* `Corrección` Las instalaciones con Shizuku/Root ya no usan por defecto un origen de archivo local que puede restringir la accesibilidad en Android 13 o posterior; se conservan los orígenes indicados explícitamente
* `Corrección` El mensaje tras instalar o actualizar correctamente una aplicación sin interfaz que se pueda abrir directamente podía confundirse con un fallo de instalación
* `Mejora` Diálogo de instalación rediseñado: la información de la aplicación se muestra en una tabla alineada (versión, tamaño, SDK y comparación de firmas) e indica si es una instalación nueva, una actualización, una reinstalación o una versión anterior; los componentes APK, los permisos y las opciones poco usadas quedan plegados por defecto; el texto tiene más interlineado y separación
* `Mejora` Con el método de autorización automático, el diálogo y el resultado de la instalación muestran el método realmente utilizado (por ejemplo, Shizuku o la confirmación del sistema)

# v1.2.1

###### 2026/10/17

* `Corrección` Completar las traducciones que faltaban en los ajustes de actualización
* `Corrección` En la interfaz en árabe, 3-Setup Installer ya no aparece invertido como Setup Installer-3
* `Mejora` Los iconos del centro de plugins usan los tamaños, posiciones, imágenes claras y oscuras y fondos circulares ajustados en Icon Studio, conservando fuentes y parámetros reproducibles
* `Mejora` Los iconos de información de la aplicación de Android comparten las imágenes y los fondos claros y oscuros de Icon Studio, conservando las imágenes transparentes del centro de plugins y las opciones del lanzador

# v1.2.0

###### 2026/10/02

* `Nuevo` Opciones avanzadas: `grantAllRequestedPermissions`, `requestUpdateOwnership`, `dexopt` (`none`/`verify`/`speed-profile`/`speed`), `installReason` y `packageSource`. Las plataformas o autorizaciones incompatibles rechazan la solicitud. none no añade compilación manual ni desactiva la compilación de Android.
* `Nuevo` Las comprobaciones de firma y listas locales de bloqueo exacto por paquete/SharedUID se aplican a todas las entradas con `BLOCKED_BY_POLICY`. Solo un dialog real permite una excepción para la firma mismatch/unknown del elemento; Android sigue verificándola. Los modos silencioso/notification no permiten esa excepción y la lista de bloqueo no puede anularse. La vista de permisos muestra declaraciones de los APK seleccionados, no permisos concedidos.
* `Nuevo` Los perfiles por origen se pueden nombrar, activar, editar y ordenar en ajustes. Se aplica el primer perfil activo que coincida con el origen y el prefijo real del paquete, sin acumular perfiles; cualquier origen incluye Inicio. Aporta valores parciales para 12 opciones por aplicación. Prevalecen las solicitudes explícitas y la página real de confirmación permite los cambios finales.
* `Mejora` Las opciones avanzadas requieren AutoJs6 5308+ y V3 con `advanced-install-options`. Sin cambios de perfil, omitir conserva el comportamiento; `false`/`none` explícito sigue requiriendo soporte. La hoja de ruta registra la publicación oficial y la validación de dispositivos.
* `Mejora` Los resultados correctos pueden incluir `updateOwner` y `dexopt` observados. null indica que Android no devuelve un owner a la identidad actual, posiblemente por visibilidad, sin demostrar ausencia global. Un error de lectura omite el campo y añade notes. Los estados DexOpt son accepted/failed/cancelled/timeout/unavailable/unknown. accepted incluye omisiones del sistema y no demuestra compilación. El fallo de este paso no cambia una instalación ya confirmada.
* `Mejora` Las solicitudes de permisos y DexOpt distinto de none requieren Shizuku/Root; verify requiere API 26+. El motivo necesita API 26+, el origen API 33+ y solicitar propiedad de actualizaciones API 34+. La propiedad solo se activa en la instalación inicial; Android puede ignorarla en actualizaciones o paquetes existentes para otro usuario. false no revoca un owner existente.
* `Mejora` La opción solicita permisos que el sistema puede conceder y puede incluir app-ops modificables por el instalador, como USE_FULL_SCREEN_INTENT en Android 14. No garantiza todos los permisos ni concede accesibilidad, superposición o permisos de firma arbitrarios. Se mantienen las restricciones restricted/system-fixed/policy-fixed sin añadir una marca allowlist.
* `Mejora` none/Dhizuku solo consulta firmas instaladas del usuario actual; Shizuku/Root consulta globalmente. Con reglas SharedUID, no poder descartar el paquete en otro usuario bloquea sin excepción.
* `Mejora` Los perfiles de la interfaz anfitriona y de scripts requieren AutoJs6 5312+ y V3 `source-profiles`. Las solicitudes antiguas o sin negociación mantienen su comportamiento. Los campos omitidos heredan valores; `false`/`auto`/`current`/`none` explícitos los sustituyen. Solo `installer`, `installReason` y `packageSource` aceptan null para restablecer; los dos últimos siguen necesitando opciones avanzadas. `interaction`, `timeout` y `continueOnError` pertenecen a toda la sesión y quedan fuera de los perfiles.
* `Mejora` Los perfiles y el orden de autorización automática se fijan al iniciar el procesamiento; editar ajustes no cambia la tarea ni los siguientes elementos del lote. El reintento confirmado mantiene todas las opciones confirmadas; el no confirmado vuelve a leer valores de entrada y perfiles. Cada reintento comprueba fuentes y firmas sin reutilizar excepciones de una sola vez. Los perfiles no omiten firmas, listas negras, autorización ni límites de Android.
* `Mejora` Tras negociar perfiles, `sourceDeleteRequested` expresa la solicitud efectiva de cada elemento correcto, no que se haya eliminado. `deleteSource: false` explícito del anfitrión prohíbe borrar; una decisión ausente o de tipo erróneo conserva los archivos con notas. El anfitrión espera los resultados y conserva archivos o alias probados compartidos con elementos fallidos, pendientes o retenidos. Las entradas externas locales también conservan URI/rutas normalizadas repetidas. `sourceDeleted` indica la limpieza real; el anfitrión nunca elimina URI content.
* `Mejora` Tamaño visual uniforme de los iconos del lanzador y del Centro de complementos, con fondos transparentes y diseños en blanco, negro o grises neutros
* `Dependencia` Actualizar installer-api.aar al contrato V3 (MPL 2.0), conservando V1/V2 y las 11 transacciones AIDL; las opciones avanzadas requieren host build 5308+. El mismo contrato V3 añade la capacidad opcional source-profiles y sus campos desde el anfitrión 5312, sin cambiar las once transacciones AIDL
* `Dependencia` Actualizar el analizador compartido de paquetes (MPL 2.0) para verificar la raíz real del manifiesto y sharedUserId y rechazar entradas ambiguas. Leer permisos desde elementos reales del espacio de nombres Android, excluir declaraciones falsas en comentarios o espacios de nombres externos y rechazar atributos compilados contradictorios.

# v1.1.0

###### 2026/10/02

* `Nuevo` `dhizuku`: requiere Android 8.0 (API 26)+, un propietario de dispositivo/perfil Dhizuku activo y permiso para el plugin. Solo opera en el usuario propietario actual y atribuye la instalación al paquete propietario real. No admite opciones shell/root de degradación, paquetes de prueba, omisión de targetSdk bajo, otros usuarios, atribución arbitraria ni conservación de datos al desinstalar. El plugin no configura propietarios.
* `Nuevo` La página del instalador predeterminado distingue preferencias normales y políticas persistentes. Las preferencias usan Shizuku o Root y dependen de la ROM. Dhizuku admite políticas persistentes en API 26-33; API 34+ se rechaza antes de modificar porque no se puede verificar la respuesta del propietario. Root usa un auxiliar con UID del sistema solo en el usuario 0 de dispositivos compatibles. No se sustituyen políticas persistentes competidoras. `persistentConfigured` registra una configuración anterior correcta, sin probar la política actual; la observación pasiva solo informa `preferred` o `none`.
* `Nuevo` `interaction: 'notification'` solo sirve para instalar: las notificaciones muestran confirmación inicial, cancelación, progreso y resultados sin diálogos de instalación del plugin. La confirmación de Android requiere tocar su notificación. El permiso, las notificaciones de la aplicación y el canal de instalación deben estar activos; de lo contrario se informa `NOTIFICATION_UNAVAILABLE`. Los demás modos toleran la falta de permiso de notificaciones. La desinstalación no admite `notification`.
* `Mejora` `none` usa la confirmación de Android. Los ajustes nuevos prueban `shizuku -> root -> dhizuku -> none` para `auto`, según disponibilidad; cada método se puede reordenar o desactivar. Los ajustes guardados con tres métodos conservan su orden relativo y métodos habilitados; Dhizuku se inserta antes de `none`, desactivado. Una elección explícita nunca cambia a otro método.
* `Mejora` Los ajustes guardan el orden y activación de los métodos, las opciones de instalación y las notificaciones. Las instalaciones locales/externas usan `dialog` por defecto y permiten elegir `auto`, `silent` o `notification`. La interfaz del anfitrión usa `dialog`; los scripts mantienen sus opciones explícitas y `auto` por defecto. Los cambios se guardan tras confirmar.
* `Dependencia` Se añade Dhizuku API 2.6.0 (MIT) para la autorización mediante propietario de dispositivo/perfil
* `Dependencia` Se actualiza `installer-api.aar` al contrato V2 (MPL 2.0), manteniendo la negociación V1 y añadiendo al final el método de instalador persistente; el origen y SHA-256 figuran en los avisos de terceros; AutoJs6 >= 6.8.0 (5307).

# v1.0.0

###### 2026/10/02

* `Sugerencia` 1.0.0 describe las funciones de instalación, gestión de aplicaciones y scripts implementadas a continuación. La publicación oficial en GitHub Releases y la inclusión en el centro de plugins siguen pendientes. La integración requiere AutoJs6 >= 6.8.0 (5299), y la API de scripts `installer` requiere la compilación 5300 o posterior. La cobertura de dispositivos y las validaciones pendientes se registran en [ROADMAP.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Setup-Installer/blob/master/ROADMAP.md).
* `Nuevo` 3-Setup Installer instala, actualiza, inspecciona y desinstala aplicaciones Android desde su inicio independiente, las entradas y scripts de AutoJs6, o solicitudes externas para abrir y compartir paquetes. Admite la confirmación de Android y operaciones privilegiadas mediante Shizuku o Root
* `Nuevo` Formatos de paquete: `.apk`, `.apks`, `.xapk`, `.apkm`, `.apkz` y archivos ZIP que contienen APK; los paquetes divididos se seleccionan para el dispositivo; los archivos `.aab` se reconocen y describen pero no se instalan
* `Nuevo` Se puede intentar eliminar el origen tras una instalación correcta. Las versiones anteriores, los paquetes de prueba, la omisión del límite de targetSdk bajo (Android 14+), la atribución del instalador y otros usuarios requieren Shizuku o Root y siguen sujetos a las restricciones de Android
* `Nuevo` La API de scripts `installer` (alias `$installer`) ofrece formas síncrona, `...Async` y de sesión para instalar paquetes individuales, por lotes o divididos, desinstalar, inspeccionar, consultar autorizadores y usuarios, y configurar el instalador predeterminado. Los fallos son objetos `InstallerError` con un `code` estable (requiere AutoJs6 >= 6.8.0 (5300)). Los scripts usan `interaction: 'auto'` por defecto e instalan en silencio cuando hay privilegios. Las acciones de instalación de la interfaz del anfitrión usan `dialog`. Si Android exige confirmación, `auto` la permite y la registra en `notes`. Elige `interaction: 'dialog'` para confirmar antes de instalar. La elección explícita `silent` falla con `AUTHORIZER_REQUIRED` si no hay privilegios o hace falta confirmación del sistema
* `Nuevo` El inicio independiente muestra la disponibilidad y autorización de Shizuku/Root, el instalador predeterminado, las tareas activas y las instalaciones recientes. Selecciona varios paquetes en el selector del sistema para instalarlos secuencialmente, continuar tras errores individuales o cancelar los elementos restantes
* `Nuevo` La confirmación muestra información de la aplicación, versiones anterior y nueva, firmas y componentes APK seleccionables. El progreso permite cancelar; los resultados muestran acciones de éxito o errores que se pueden copiar. La instalación por lotes muestra el estado de cada elemento
* `Nuevo` Notificaciones de progreso en primer plano, cancelación y resultados. Denegar el permiso de notificaciones no impide la instalación
* `Nuevo` Abre o comparte uno o varios paquetes, incluidos los archivos APKS compartidos por MT Manager. Varios paquetes entran en una cola secuencial. Los elementos externos fallidos se pueden reintentar mientras su URI y acceso sigan disponibles
* `Nuevo` La gestión de aplicaciones instaladas permite buscar por nombre o paquete, ordenar por nombre, fecha de instalación o actualización, y mostrar aplicaciones del sistema. Abre una aplicación o su información del sistema, o revisa y confirma su desinstalación. Shizuku o Root pueden desinstalar después sin otra confirmación del sistema y conservar los datos si se solicita; en otros casos se usa la confirmación de Android
* `Nuevo` La tarjeta de inicio y los ajustes abren la misma página del instalador predeterminado, con acciones privilegiadas para establecerlo o quitarlo y guía hacia los ajustes del sistema sin privilegios. Las políticas OEM pueden impedir el cambio o exigir borrar el controlador anterior. Los scripts conservan `installer.isDefault`, `installer.setDefault` y `setDefaultAsync`; los resultados reflejan la respuesta del dispositivo
* `Nuevo` Los ajustes guardan el orden y los métodos de autorización habilitados, las opciones de instalación y las notificaciones de progreso. Las instalaciones locales y externas usan `dialog` por defecto; las opciones `auto` o `silent` guardadas explícitamente se aplican. Las solicitudes del anfitrión/scripts conservan sus opciones explícitas, y la API de scripts mantiene `auto` por defecto. Las selecciones se guardan solo al confirmar
* `Nuevo` La apariencia incluye idioma, modo nocturno, color del tema e icono del lanzador. Los tres primeros siguen AutoJs6 por defecto y admiten ajustes locales; sin anfitrión se usan el idioma y modo del sistema y el color predeterminado. Los iconos ofrecen modos claro, oscuro, automático y transparente; el automático sigue el sistema, sujeto a la caché y las máscaras del lanzador
* `Nuevo` El historial privado conserva hasta 200 elementos con paquete, nombre, versiones anterior/nueva, resultado, fecha, origen (anfitrión/script/externo/inicio), autorización y detalles del error. Elimina un registro o borra el historial sin desinstalar aplicaciones ni eliminar archivos de origen. Tras finalizar el proceso, los elementos incompletos se marcan como cancelados y nunca se reanudan automáticamente
* `Nuevo` Los ajustes incluyen Acerca de y el historial de versiones integrado en diez idiomas. La búsqueda manual de actualizaciones utiliza la API GitHub Releases del plugin con un intervalo de 12 horas, resultados en caché y gestión de versiones ignoradas. Las páginas de publicación se abren en el navegador; las actualizaciones no se descargan ni instalan automáticamente
* `Nuevo` README, instrucciones del centro de plugins y registro de cambios en 10 idiomas
* `Mejora` Las fuentes con acceso aleatorio evitan una copia completa en caché, y los flujos se almacenan temporalmente cuando es necesario. Se admiten paquetes divididos en ZIP, AAB solo permite inspección y se rechazan fuentes modificadas
* `Mejora` Solo se intenta eliminar tras una instalación correcta. Si la instalación falla, se cancela o agota el tiempo, el origen siempre se conserva. Un fallo de eliminación no cambia una instalación correcta, y el proveedor externo puede rechazarla. En los scripts, el anfitrión aplica `deleteSource` a rutas y orígenes `file://`, y conserva los orígenes `content://`. Revisa `sourceDeleted` y `notes`. En un lote, los elementos con éxito confirmado siguen aplicando `deleteSource` aunque otro falle o se cancele el resto de la cola
* `Mejora` Las instalaciones simultáneas del mismo paquete se ejecutan en serie entre usuarios y métodos de autorización, conservando la cancelación y los plazos de espera, y se limpian los directorios temporales inactivos durante más de 24 horas
* `Mejora` Reintentar una vez una conexión privilegiada interrumpida mientras se establece; las instalaciones y desinstalaciones ya iniciadas nunca se repiten automáticamente
* `Dependencia` Se añade Shizuku API 13.1.5 (`dev.rikka.shizuku:api`, `dev.rikka.shizuku:provider`) para el modo de autorización Shizuku
* `Dependencia` Se añade libsu 6.0.0 (`com.github.topjohnwu.libsu:core`, `service`) para el modo de autorización Root
* `Dependencia` Se añade AndroidHiddenApiBypass 6.1 para las API ocultas del instalador de paquetes que usa el servicio privilegiado
* `Dependencia` Se añade `common-plugin-api.aar` (módulo de AutoJs6 `plugin-api/common-plugin-api`, build del host 6.8.0 / 5298, MPL 2.0) como contrato de plugin compartido, con hash bloqueado en `locks/host-api-aars.lock`
* `Dependencia` Se añade `installer-api.aar` (AutoJs6, MPL 2.0) para el contrato de instalación; el origen y SHA-256 figuran en los avisos de terceros
* `Dependencia` Se añade `package-archive-parser.aar` (AutoJs6, MPL 2.0) para inspeccionar APK y contenedores y seleccionar partes; el origen y SHA-256 figuran en los avisos de terceros
