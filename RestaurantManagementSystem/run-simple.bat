@echo off
echo ========================================
echo Restaurant Management System
echo Simple Standalone Version
echo ========================================
echo.

echo Checking Java installation...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java JDK 8 or higher
    echo Download from: https://adoptium.net/
    echo.
    pause
    exit /b 1
)

echo Java found! Compiling application...
javac -encoding UTF-8 SimpleRestaurantApp.java
if %errorlevel% neq 0 (
    echo ERROR: Compilation failed
    echo Please check the error messages above
    echo.
    pause
    exit /b 1
)

echo Compilation successful! Starting application...
echo.
echo ========================================
echo Login Credentials:
echo Username: admin
echo Password: admin
echo ========================================
echo.

java SimpleRestaurantApp

echo.
echo Application closed.
pause 