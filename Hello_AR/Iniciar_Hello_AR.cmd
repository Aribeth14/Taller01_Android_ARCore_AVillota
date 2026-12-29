@echo off
setlocal
set "ANDROID_HOME=%LOCALAPPDATA%\Android\Sdk"
set "ANDROID_SDK_ROOT=%ANDROID_HOME%"
set "EMU=%LOCALAPPDATA%\HelloAR35\emulator\emulator.exe"
set "ADB=%ANDROID_HOME%\platform-tools\adb.exe"
set "ANDROID_SERIAL=emulator-5560"
if not exist "%EMU%" goto fallo
if not exist "%ADB%" goto fallo
if not exist "%USERPROFILE%\.android\avd\Hello_AR_30.ini" goto fallo
"%ADB%" devices | findstr /b "emulator-5560" >nul && goto esperar
start "" "%EMU%" -avd Hello_AR_30 -no-snapshot -port 5560 -feature -Vulkan -gpu swiftshader_indirect -memory 1536 -cores 2 -no-audio -no-boot-anim
:esperar
echo Esperando a que Android termine de arrancar...
for /l %%i in (1,1,90) do (
  "%ADB%" shell getprop sys.boot_completed 2>nul | findstr /b "1" >nul && goto abrir
  timeout /t 5 /nobreak >nul
)
goto fallo
:abrir
"%ADB%" emu avd name | findstr /b "Hello_AR_30" >nul || goto fallo
"%ADB%" shell input keyevent 82
"%ADB%" shell am start -W -n com.google.ar.core.examples.kotlin.helloar/.HelloArActivity || goto fallo
exit /b 0
:fallo
echo Comprueba Hello_AR_30, el puerto 5560 y la instalacion de HelloAR35.
pause
exit /b 1
