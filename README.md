# EXPLORA AR | Taller 01

### Android nativo y realidad aumentada

**Estudiante:** Ariana Elizabeth Villota Jácome  
**Institución:** Escuela Politécnica Nacional — ESFOT  
**Asignatura:** Desarrollo de Aplicaciones Móviles  
**Periodo:** 2026

---

## 01 · Descripción del proyecto

Este taller tiene como objetivo conocer el desarrollo de aplicaciones nativas para Android mediante Kotlin e implementar una experiencia de realidad aumentada utilizando ARCore.

Durante el desarrollo se realizaron dos aplicaciones independientes, aplicando conocimientos de navegación, diseño de interfaces, configuración del entorno y acceso a las funcionalidades del dispositivo.

| Explora Android | Explora AR |
|:---|:---|
| Aplicación nativa desarrollada con Kotlin y Jetpack Compose. | Aplicación de realidad aumentada basada en el ejemplo oficial Hello AR de Google. |
| Validación de datos y saludo personalizado. | Acceso a la cámara y búsqueda de superficies. |
| Navegación entre pantallas. | Configuración de profundidad y colocación instantánea. |
| Interfaz personalizada. | Interfaz personalizada en español y tonos verde olivo. |

---

## 02 · Descarga de aplicaciones

| Aplicación | Archivo instalable |
|:---|:---:|
| Explora Android | [Descargar APK](APK/AppNativa_AVillota.apk?raw=true) |
| Explora AR | [Descargar APK](APK/Explora_AR_AVillota.apk?raw=true) |

> Los archivos corresponden a compilaciones de depuración para dispositivos Android.

---

## 03 · Diseño y personalización de Explora AR

La interfaz original de Hello AR fue personalizada utilizando una paleta de colores verde olivo, elementos visuales más organizados e instrucciones en español.

### Recorrido por la aplicación

| Cámara virtual | Menú de configuración | Colocación instantánea |
|:---:|:---:|:---:|
| <img src="Capturas/Hello_AR_02_inicio.png" width="230" alt="Cámara virtual"> | <img src="Capturas/Hello_AR_03_menu.png" width="230" alt="Menú de configuración"> | <img src="Capturas/Hello_AR_06_seleccion.png" width="230" alt="Colocación instantánea"> |
| Pantalla principal | Opciones de realidad aumentada | Preferencia seleccionada |

### Características de la personalización

- Interfaz en español.
- Paleta de colores verde olivo y beige.
- Incorporación de información de la estudiante.
- Organización de las instrucciones de uso.
- Personalización de los elementos visuales.
- Conservación de las funcionalidades originales de ARCore.

---

## 04 · Tecnologías utilizadas

| Tecnología | Función dentro del proyecto |
|:---|:---|
| **Kotlin** | Lenguaje de programación utilizado en ambas aplicaciones. |
| **Jetpack Compose** | Desarrollo de la interfaz de la aplicación nativa. |
| **Android Studio** | Entorno de desarrollo, configuración y compilación. |
| **Android SDK** | Herramientas y bibliotecas para Android. |
| **Gradle** | Gestión de dependencias y generación de APK. |
| **ARCore** | Integración de funcionalidades de realidad aumentada. |
| **Android Emulator** | Ejecución y pruebas en dispositivos virtuales. |
| **ADB** | Comunicación, instalación y diagnóstico de dispositivos. |
| **Git y GitHub** | Control de versiones y almacenamiento del proyecto. |

---

## 05 · Entorno de desarrollo

Los proyectos se encuentran organizados en carpetas independientes y pueden abrirse por separado desde Android Studio.

### Versiones y configuraciones

| Componente | Versión o configuración |
|:---|:---|
| Lenguaje de programación | Kotlin |
| JDK | 17 o compatible |
| SDK mínimo | API 24 |
| SDK de compilación de Explora AR | API 37 |
| ARCore | 1.58.0 |
| Android Emulator | 35.6.11 |
| Dispositivo virtual inicial | Pixel 6 API 34 |
| Dispositivo virtual alternativo | Hello_AR_30 |
| Cámara virtual | VirtualScene |
| Procesamiento gráfico del AVD alternativo | SwiftShader |
| Memoria RAM del emulador alternativo | 1536 MB |
| Procesadores | 2 núcleos |
| Resolución | 540 × 960 |

---

## 06 · Instalación y ejecución

### Explora Android

1. Descargar el [APK de Explora Android](APK/AppNativa_AVillota.apk).
2. Instalar la aplicación en un dispositivo Android.
3. Abrir la aplicación desde su icono.
4. Ingresar un nombre en el campo de texto.
5. Presionar el botón para visualizar el saludo personalizado.
6. Comprobar la navegación hacia la segunda pantalla.

### Explora AR

1. Descargar el [APK de Explora AR](APK/Explora_AR_AVillota.apk).
2. Verificar que el dispositivo sea compatible con ARCore.
3. Instalar Google Play Services para AR, si es necesario.
4. Abrir la aplicación y conceder el permiso de cámara.
5. Apuntar hacia una superficie plana con textura y buena iluminación.
6. Mover lentamente el dispositivo para iniciar la detección.
7. Tocar el plano detectado para colocar un modelo 3D.
8. Mover la cámara para comprobar si el objeto permanece anclado.
9. Utilizar el menú de configuración para consultar las opciones disponibles.

> La detección de superficies y el anclaje de objetos dependen de la compatibilidad del dispositivo y de las condiciones de seguimiento de ARCore.

---

## 07 · Compilación de los proyectos

### Aplicación nativa

Desde la raíz del repositorio, ejecutar en PowerShell:

```powershell
Set-Location App_Nativa
.\gradlew.bat assembleDebug
```

### Aplicación de realidad aumentada

Desde la raíz del repositorio, ejecutar:

```powershell
Set-Location Hello_AR
.\gradlew.bat --max-workers=1 --no-daemon :app:assembleDebug
```

Se utilizó un solo trabajador de Gradle para reducir el consumo de recursos durante la compilación de Explora AR.

### Ubicación de los APK generados

| Aplicación | Ruta |
|:---|:---|
| Explora Android | `App_Nativa/app/build/outputs/apk/debug/app-debug.apk` |
| Explora AR | `Hello_AR/app/build/outputs/apk/debug/app-debug.apk` |

Las copias de entrega se encuentran disponibles en la carpeta [APK](APK).

---

## 08 · Resultados de las pruebas

| Prueba realizada | Estado | Resultado observado |
|:---|:---:|:---|
| Compilación | Completado | Se generó el APK de depuración. |
| Instalación | Completado | La aplicación se instaló en el emulador. |
| Inicio de la aplicación | Completado | Se comprobó la apertura desde su icono. |
| Cámara | Completado | Se visualizó la habitación virtual mediante VirtualScene. |
| Menú de configuración | Completado | Se visualizaron las opciones disponibles. |
| Colocación instantánea | Parcial | Se comprobó la selección y almacenamiento de la preferencia. |
| Profundidad | Limitado | El emulador presentó un aviso de incompatibilidad. |
| Detección de superficies | Pendiente | ARCore perdió el seguimiento durante las pruebas. |
| Colocación de objetos 3D | Pendiente | No se pudo confirmar la colocación y el anclaje. |
| Estabilidad | Parcial | Se presentaron bloqueos temporales y se recuperó la cámara al reiniciar. |

---

## 09 · Evidencias de funcionamiento

### Inicio y configuración

| Inicio de la aplicación | Compatibilidad de profundidad |
|:---:|:---:|
| <img src="Capturas/Hello_AR_01_icono.png" width="260" alt="Inicio de la aplicación"> | <img src="Capturas/Hello_AR_04_profundidad.png" width="260" alt="Compatibilidad de profundidad"> |
| Icono de Explora AR | Aviso de compatibilidad |

### Pruebas de realidad aumentada

| Prueba de superficie | Recuperación de la cámara |
|:---:|:---:|
| <img src="Capturas/Hello_AR_07_prueba_suelo.png" width="260" alt="Prueba de superficie"> | <img src="Capturas/Hello_AR_10_camara_recuperada.png" width="260" alt="Recuperación de la cámara"> |
| Exploración del suelo virtual | Cámara recuperada después del reinicio |

### Búsqueda y configuración de superficies

| Búsqueda de superficies | Configuración seleccionada |
|:---:|:---:|
| <img src="Capturas/Hello_AR_11_busqueda.png" width="260" alt="Búsqueda de superficies"> | <img src="Capturas/Hello_AR_12_opciones.png" width="260" alt="Configuración seleccionada"> |
| Inicio de la búsqueda | Activación de la preferencia |

<details>
<summary><strong>Consultar todas las evidencias del taller</strong></summary>

<br>

Las capturas adicionales correspondientes a la configuración del entorno, el desarrollo de la aplicación nativa y las pruebas de realidad aumentada se encuentran disponibles en la carpeta:

[Consultar galería completa de capturas](Capturas)

</details>

---

## 10 · Dificultades encontradas y soluciones

Durante el desarrollo del taller se presentaron dificultades relacionadas con la compatibilidad de ARCore, la inicialización de la cámara y el rendimiento del emulador.

### Diagnóstico de los problemas

| Problema encontrado | Solución aplicada |
|:---|:---|
| Incompatibilidad del teléfono con Google Play Services para AR. | Se utilizó un dispositivo virtual para realizar las pruebas. |
| Error durante la creación de la sesión de ARCore. | Se revisaron los registros de Logcat y la configuración de la cámara. |
| Limitaciones gráficas de OpenGL. | Se redujo a 16 la cantidad de muestras del filtro de iluminación. |
| Error relacionado con el identificador de la cámara. | Se utilizó el dispositivo virtual alternativo Hello_AR_30. |
| Consumo elevado de recursos. | Se redujeron la resolución y los recursos asignados al emulador. |
| Bloqueos temporales de la aplicación. | Se reinició la aplicación y se recuperó el funcionamiento de la cámara. |
| Pérdida de seguimiento de ARCore. | Se realizaron pruebas adicionales de movimiento y búsqueda de superficies. La validación quedó pendiente. |

### Diagnóstico técnico de ARCore

El dispositivo virtual Pixel 6 API 34 exponía la cámara trasera con el identificador 10, mientras que ARCore solicitaba la cámara 0. Esto ocasionaba errores durante la creación de la sesión.

Para solucionar este problema se utilizó un dispositivo virtual alternativo denominado **Hello_AR_30**, junto con Android Emulator 35.6.11 y VirtualScene.

Con esta configuración se consiguió recibir imágenes de la cámara con marcas de tiempo positivas y visualizar el entorno virtual.

También se modificó la cantidad de muestras del filtro de iluminación en el archivo `HelloArRenderer.kt`, debido a las limitaciones gráficas del entorno.

### Lanzador de Windows

Se incorporó un lanzador que depende del AVD local, de la aplicación instalada y de Android Emulator 35.6.11, ubicado en:

```text
%LOCALAPPDATA%\HelloAR35
```

El dispositivo virtual alternativo utiliza dos núcleos, 1536 MB de memoria RAM, SwiftShader y una resolución de 540 × 960.

### Limitaciones de las pruebas

Aunque se consiguió recuperar el funcionamiento de la cámara y comprobar las opciones de configuración, no fue posible completar la validación de la detección de superficies y del anclaje de objetos 3D.

Estas limitaciones quedaron documentadas mediante capturas, registros de errores y evidencias de compilación.

### Documentación técnica complementaria

| Documento | Acceso |
|:---|:---:|
| Informe técnico de pruebas | [Consultar documento](Hello_AR/PRUEBAS_Hello_AR.md) |
| Registro de errores Logcat | [Consultar registro](Hello_AR/Logcat_Hello_AR.txt) |
| Lanzador de Windows | [Consultar archivo](Hello_AR/Iniciar_Hello_AR.cmd) |

---

## 11 · Estructura del repositorio

```text
Taller01_Android_ARCore_AVillota/
│
├── App_Nativa/
│   ├── app/
│   └── Archivos de configuración
│
├── Hello_AR/
│   ├── app/
│   ├── LICENSE
│   ├── PRUEBAS_Hello_AR.md
│   ├── Logcat_Hello_AR.txt
│   └── Iniciar_Hello_AR.cmd
│
├── APK/
│   ├── AppNativa_AVillota.apk
│   └── Explora_AR_AVillota.apk
│
├── Capturas/
│
└── README.md
```

### Archivos del taller

- [App_Nativa](App_Nativa) contiene la aplicación en Jetpack Compose.
- [Hello_AR](Hello_AR) contiene el proyecto basado en el ejemplo Hello AR de Google, con su [licencia](Hello_AR/LICENSE).
- [APK](APK) contiene los dos instaladores.
- [Capturas](Capturas) reúne las evidencias de configuración, la aplicación nativa y las pruebas de AR.

---

## 12 · Preguntas de reflexión

### 1. ¿Qué diferencias encontró entre el desarrollo nativo y Flutter e Ionic?

El desarrollo nativo con Kotlin permite trabajar directamente con las herramientas y funcionalidades de Android. A diferencia de Flutter e Ionic, que permiten desarrollar aplicaciones para diferentes plataformas, Kotlin ofrece una integración directa con Android.

Durante este taller pude conocer mejor la estructura de un proyecto nativo, la configuración de sus dependencias y el proceso de compilación.

### 2. ¿Qué función cumplen Gradle y Android SDK?

Gradle permite gestionar las dependencias, automatizar la compilación del proyecto y generar los archivos APK.

Por otro lado, Android SDK proporciona las herramientas y bibliotecas necesarias para desarrollar, ejecutar y probar aplicaciones Android.

Ambos componentes son importantes para que el proyecto pueda compilarse y ejecutarse correctamente.

### 3. ¿Qué sensores utiliza una aplicación de realidad aumentada?

Una aplicación de realidad aumentada utiliza principalmente la cámara, el acelerómetro y el giroscopio.

La cámara permite reconocer el entorno, mientras que el acelerómetro y el giroscopio ayudan a identificar los movimientos y la orientación del dispositivo.

La combinación de estos componentes permite estimar la posición del dispositivo dentro del espacio.

### 4. ¿Qué función cumple ARCore?

ARCore permite integrar elementos virtuales dentro del entorno real mediante el seguimiento del movimiento, la detección de superficies y la estimación de la iluminación.

Estas funcionalidades permiten colocar objetos virtuales y mantenerlos en una posición determinada mientras el usuario mueve el dispositivo.

### 5. ¿Qué aplicación empresarial podría desarrollar utilizando realidad aumentada?

Desarrollaría una aplicación para una empresa de muebles que permita a los clientes visualizar mesas, sillas y otros productos dentro de sus hogares antes de realizar una compra.

Esta aplicación ayudaría a conocer cómo se verían los productos en un espacio determinado, mejorando la experiencia del cliente y facilitando la decisión de compra.

---

## 13 · Conclusión

El desarrollo de este taller me permitió conocer el funcionamiento de las aplicaciones nativas en Android utilizando Kotlin, además de comprender cómo se integra la realidad aumentada mediante ARCore.

Durante las pruebas se presentaron dificultades relacionadas con la compatibilidad del dispositivo y el rendimiento del emulador. A pesar de estas limitaciones, fue posible compilar las aplicaciones, personalizar sus interfaces y recuperar el funcionamiento de la cámara.

Esta experiencia me permitió comprender la importancia de verificar la compatibilidad de los dispositivos, revisar los registros de errores y realizar pruebas durante el desarrollo de aplicaciones móviles.

---

## 14 · Referencias

- Android Developers. (s. f.). *Documentación para desarrolladores de Android*. https://developer.android.com/

- Google for Developers. (s. f.). *ARCore*. https://developers.google.com/ar

- Google. (s. f.). *ARCore SDK for Android*. GitHub. https://github.com/google-ar/arcore-android-sdk

- JetBrains. (s. f.). *Kotlin documentation*. https://kotlinlang.org/docs/home.html

---

<div align="center">

**EXPLORA ANDROID & EXPLORA AR**

Desarrollo de Aplicaciones Móviles

Ariana Elizabeth Villota Jácome

Escuela Politécnica Nacional · ESFOT · 2026

</div>
