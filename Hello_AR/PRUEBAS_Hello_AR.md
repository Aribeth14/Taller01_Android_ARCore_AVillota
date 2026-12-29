# Pruebas de Explora AR

El APK de depuración compiló y se instaló. El inicio desde el icono abrió VirtualScene. El seguimiento y la estabilidad siguen pendientes.

## Entorno y diagnóstico

En el Pixel 6 API 34, Logcat mostró `getCameraCharacteristics ... unknown device 0`. Android anunciaba la trasera con ID 10 y la frontal con ID 1. La construcción de la sesión fallaba antes de dibujar la cámara. El Pixel 6 se conserva sin cambios permanentes.

El AVD independiente `Hello_AR_30` usa Google APIs 30 x86_64 y publica la trasera como 0. Con Emulator 37.2.12 se observaron marcas de tiempo negativas repetidas. Con Emulator 35.6.11, VirtualScene, SwiftShader, Vulkan desactivado y Google Play Services para AR 1.58.0 x86 para emulador se recibieron tiempos positivos e imágenes. Esta solución local requiere la instalación separada en `%LOCALAPPDATA%\HelloAR35`. El lanzador apunta a esa instalación y al puerto 5560.

## Resultados

| Prueba | Observación |
|---|---|
| Compilación e instalación | `:app:assembleDebug` completó 37 tareas en 49 s. ADB instaló el APK con éxito. Gradle advierte sobre Jetifier, funciones obsoletas y el atributo package del manifiesto. |
| [Icono](../Capturas/Hello_AR_01_icono.png) e [inicio](../Capturas/Hello_AR_02_inicio.png) | Se tocó Explora AR en el cajón de aplicaciones. Se abrió la cámara tras una carga lenta. |
| [Menú](../Capturas/Hello_AR_03_menu.png) y [profundidad](../Capturas/Hello_AR_04_profundidad.png) | El engranaje abrió ambas opciones. La advertencia de Depth API corresponde a un dispositivo sin soporte de profundidad. |
| [Colocación instantánea](../Capturas/Hello_AR_05_instantanea.png) y [casilla](../Capturas/Hello_AR_06_seleccion.png) | Se comprobó la selección, la cancelación y el guardado. Tras reabrir la app, la preferencia instant_placement_enabled seguía en true. |
| [Detección y toques](../Capturas/Hello_AR_07_prueba_suelo.png) | Se inclinó y desplazó la cámara y se tocó el área visible. No se confirmó un plano ni un objeto anclado. |
| [Estabilidad](../Capturas/Hello_AR_08_aviso_camara.png) | La app avisó que la cámara no estaba disponible. Durante la sesión se produjo un cierre nativo. |

El [extracto de Logcat](Logcat_Hello_AR.txt) recoge pérdidas de seguimiento, intervalos de hasta 1.270 ms en las líneas seleccionadas, saturación del búfer de sensores y un SIGABRT en libarcore_c.so. La traza no permite atribuir el cierre a una acción concreta. El código de colocación exige TRACKING incluso con colocación instantánea. Para completar la prueba hace falta observar un plano, colocar el objeto y confirmar que permanece anclado al mover la cámara, preferiblemente en un teléfono compatible.

## Segunda ejecución y cierre

Al [reabrir desde el icono](../Capturas/Hello_AR_09_reinicio.png), la interfaz volvió a cargar. Tras recentrar la cámara se [recuperó la escena](../Capturas/Hello_AR_10_camara_recuperada.png). Los toques con colocación instantánea activa tampoco confirmaron un objeto. Logcat volvió a mostrar kNotTracking y una pausa de 1.712 ms. Android registró un ANR del menú emergente a las 00:33:04 del emulador, tras esperar 5.543 ms por un evento de foco. No se puede considerar estable el menú.

La preferencia seguía activa tras el intento de desmarcarla. Se detuvo la app, se restauró directamente mediante ADB el valor original false en el AVD de prueba y se verificó antes de cerrarlo. La compilación final terminó correctamente en 36 s, con las 37 tareas al día. El SHA-256 del APK coincide con el instalado y probado.

`D94C634C2F6858F94F46595AE67CDEC8EAE7FEF37774BD430B718096E3B8FE69`

## Cambios y reproducción

- El lanzador local Iniciar_Hello_AR.cmd solicita 1.536 MB, dos núcleos, sin audio ni animación de arranque. La prueba usó esos parámetros directamente. El AVD local pasó de 720 × 1280 a 540 × 960 y de 320 a 240 dpi. Se redujo un 43,75 % la cantidad de píxeles por imagen. El equipo sigue presentando lentitud.
- Se añadieron este informe, el extracto y las capturas. El cambio de 32 a 16 muestras en HelloArRenderer.kt era previo. No se editaron fuentes Kotlin, interfaz ni dependencias durante estas pruebas.
- Para recompilar en PowerShell con JDK configurado, ejecutar `.\gradlew.bat --offline --max-workers=1 --no-daemon '-Dorg.gradle.jvmargs=-Xmx1024m' :app:assembleDebug`. El lanzador abre la aplicación ya instalada. Para repetir la prueba desde el icono, cerrar la app y tocar Explora AR en el cajón de aplicaciones del AVD.
