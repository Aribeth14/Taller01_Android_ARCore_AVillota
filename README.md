# Explora AR · Taller 01

**Ariana Elizabeth Villota Jácome** · Escuela Politécnica Nacional

Desarrollo de Aplicaciones Móviles · 2026

Este taller reúne dos aplicaciones Android en Kotlin. **Explora Android** valida un nombre y muestra un saludo personalizado. **Explora AR** utiliza la cámara y ARCore para buscar superficies y permitir la colocación de un modelo 3D cuando hay seguimiento.

[Descargar Explora AR](APK/Explora_AR_AVillota.apk?raw=true) · [Ver video de pruebas](Video/Explora_AR.mp4) · [Consultar informe técnico](Hello_AR/PRUEBAS_Hello_AR.md)

## Recorrido por Explora AR

| Cámara virtual | Menú de configuración | Colocación instantánea |
|:---:|:---:|:---:|
| <img src="Capturas/Hello_AR_02_inicio.png" width="230" alt="Explora AR en la habitación virtual"> | <img src="Capturas/Hello_AR_03_menu.png" width="230" alt="Menú con dos opciones de configuración"> | <img src="Capturas/Hello_AR_06_seleccion.png" width="230" alt="Casilla de colocación instantánea marcada"> |

La interfaz conserva los tonos verde olivo y las instrucciones en español. El [video de 40 segundos](Video/Explora_AR.mp4?raw=true) presenta ocho capturas reales con explicaciones. Es un montaje de las pruebas realizadas en el emulador.

## Instalación y uso

1. Para la experiencia de realidad aumentada, instala el [APK de Explora AR](APK/Explora_AR_AVillota.apk) en un dispositivo compatible con ARCore y Google Play Services para AR. Para probar el saludo, instala el [APK de Explora Android](APK/AppNativa_AVillota.apk).
2. Abre **Explora AR** desde su icono y concede permiso para usar la cámara.
3. Apunta a una mesa o suelo con textura y buena iluminación. Desplaza lentamente el teléfono de lado a lado hasta que aparezca el mensaje **¡Superficie detectada!**
4. Toca el plano visible. Para comprobar el anclaje, mueve la cámara y observa si el modelo permanece en el punto elegido.
5. Abre el engranaje para cambiar la colocación instantánea o consultar la disponibilidad de profundidad.

## Resultados de las pruebas

| Prueba | Resultado observado |
|---|---|
| Compilación e instalación | El APK de depuración compiló, se instaló y abrió desde el [icono](Capturas/Hello_AR_01_icono.png). |
| Cámara y menú | VirtualScene mostró la habitación. El menú abrió ambas opciones y guardó la preferencia de colocación. |
| Profundidad | El emulador mostró el [aviso de dispositivo incompatible](Capturas/Hello_AR_04_profundidad.png). |
| Detección de superficies | Pendiente. Se inició la búsqueda, pero ARCore perdió el seguimiento durante el [recorrido por el suelo](Capturas/Hello_AR_07_prueba_suelo.png). |
| Objeto 3D | Pendiente. Al tocar la escena no se pudo confirmar un objeto anclado. |
| Estabilidad | Durante una sesión prolongada hubo un cierre nativo y un bloqueo temporal del menú. Al reiniciar se [recuperó la cámara](Capturas/Hello_AR_10_camara_recuperada.png). |

<details>
<summary>Capturas adicionales del emulador</summary>

| Búsqueda de superficies | Opción seleccionada |
|:---:|:---:|
| <img src="Capturas/Hello_AR_11_busqueda.png" width="245" alt="Mensaje de búsqueda de superficies"> | <img src="Capturas/Hello_AR_12_opciones.png" width="245" alt="Diálogo del emulador con la casilla activada"> |

La primera captura muestra el inicio de la búsqueda. La segunda documenta el ajuste seleccionado. Para completar la validación hacen falta una captura del plano detectado y una prueba de que el objeto permanece anclado.

</details>

## Entorno de desarrollo

Abre [App_Nativa](App_Nativa) o [Hello_AR](Hello_AR) por separado en Android Studio. Ambos proyectos requieren Android API 24 como mínimo. Para compilar Explora AR se utilizó JDK 17 o compatible, SDK de compilación 37 y ARCore 1.58.0.

Desde la raíz del repositorio, en PowerShell, ejecuta el siguiente bloque para compilar Explora AR con un solo trabajador de Gradle.

```powershell
Set-Location Hello_AR
.\gradlew.bat --max-workers=1 --no-daemon :app:assembleDebug
```

El APK generado queda en `Hello_AR/app/build/outputs/apk/debug/app-debug.apk`. La copia de entrega es una compilación de depuración con firma APK v2. La prueba local utilizó 16 muestras en el filtro de iluminación de `HelloArRenderer.kt`.

### Diagnóstico de ARCore

El Pixel 6 API 34 exponía la cámara trasera con el identificador 10. ARCore solicitaba la cámara 0 y fallaba al crear la sesión. El dispositivo virtual alternativo **Hello_AR_30** expuso la cámara 0. Con Android Emulator 35.6.11 y VirtualScene se recibieron imágenes con marcas de tiempo positivas.

El [lanzador de Windows](Hello_AR/Iniciar_Hello_AR.cmd) depende del AVD local, de la aplicación instalada y de Emulator 35.6.11 en `%LOCALAPPDATA%\HelloAR35`. Usa dos núcleos, 1.536 MB de RAM y SwiftShader. La resolución del AVD de prueba es 540 × 960. El [extracto de Logcat](Hello_AR/Logcat_Hello_AR.txt) documenta los problemas de seguimiento restantes.

## Archivos del taller

- [App_Nativa](App_Nativa) contiene la aplicación en Jetpack Compose.
- [Hello_AR](Hello_AR) contiene el proyecto basado en el ejemplo Hello AR de Google, con su [licencia](Hello_AR/LICENSE).
- [APK](APK) contiene los dos instaladores.
- [Capturas](Capturas) reúne las evidencias de configuración, la aplicación nativa y las pruebas de AR.
- [Video](Video) contiene el recorrido visual en MP4.
