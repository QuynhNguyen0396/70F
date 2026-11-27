@echo off
cd /d "%~dp0"
where gradle >nul 2>nul
if errorlevel 1 (
 echo Install Gradle 8.9 and add it to PATH, or open this project in Android Studio.
 pause
 exit /b 1
)
call gradle assembleDebug
if errorlevel 1 exit /b 1
echo APK: app\build\outputs\apk\debug\app-debug.apk
pause
