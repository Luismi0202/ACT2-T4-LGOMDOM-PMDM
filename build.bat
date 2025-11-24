@echo off
REM Script de compilación para la aplicación ACT2-T4-PMDM-MAPSAPI (Windows)

echo.
echo ╔════════════════════════════════════════════════════════╗
echo ║  ACT2-T4-PMDM-MAPSAPI - Script de Compilacion         ║
echo ║  Windows - Batch Script                               ║
echo ╚════════════════════════════════════════════════════════╝
echo.

REM Verificar que el script se ejecuta desde la raíz del proyecto
if not exist "gradlew.bat" (
    echo Error: Este script debe ejecutarse desde la raiz del proyecto
    pause
    exit /b 1
)

echo Selecciona una opcion:
echo.
echo 1. Limpiar y compilar (Clean Build)
echo 2. Compilar Debug APK
echo 3. Compilar Release APK
echo 4. Instalar en dispositivo
echo 5. Ejecutar tests
echo 6. Sincronizar Gradle
echo.

set /p option="Opcion [1-6]: "

if "%option%"=="1" (
    echo.
    echo [INFO] Limpiando proyecto...
    call gradlew.bat clean
    echo [INFO] Compilando proyecto...
    call gradlew.bat build
    echo.
    echo [SUCCESS] Compilacion completada
    pause
    exit /b 0
)

if "%option%"=="2" (
    echo.
    echo [INFO] Compilando APK Debug...
    call gradlew.bat assembleDebug
    echo.
    echo [SUCCESS] APK Debug compilado
    echo.
    echo Ubicacion: app\build\outputs\apk\debug\app-debug.apk
    pause
    exit /b 0
)

if "%option%"=="3" (
    echo.
    echo [INFO] Compilando APK Release...
    call gradlew.bat assembleRelease
    echo.
    echo [SUCCESS] APK Release compilado
    echo.
    echo Ubicacion: app\build\outputs\apk\release\app-release.apk
    pause
    exit /b 0
)

if "%option%"=="4" (
    echo.
    echo [INFO] Instalando en dispositivo...
    call gradlew.bat installDebug
    echo.
    echo [SUCCESS] APK instalado correctamente
    pause
    exit /b 0
)

if "%option%"=="5" (
    echo.
    echo [INFO] Ejecutando tests...
    call gradlew.bat test
    echo.
    echo [SUCCESS] Tests completados
    pause
    exit /b 0
)

if "%option%"=="6" (
    echo.
    echo [INFO] Sincronizando Gradle...
    call gradlew.bat sync
    echo.
    echo [SUCCESS] Sincronizacion completada
    pause
    exit /b 0
)

echo.
echo [ERROR] Opcion no valida
pause
exit /b 1

