@echo off
setlocal enabledelayedexpansion

echo ========================================
echo Restaurant Management System Setup
echo ========================================
echo.

:: Check if Java is installed
echo Checking Java installation...
java -version >nul 2>&1
if %errorlevel% equ 0 (
    echo ✓ Java is already installed
    goto :compile
) else (
    echo ✗ Java not found
    goto :install_java
)

:install_java
echo.
echo Java is not installed. Installing Java...
echo.

:: Check if Chocolatey is available
where choco >nul 2>&1
if %errorlevel% equ 0 (
    echo Using Chocolatey to install Java...
    choco install openjdk -y
    if %errorlevel% equ 0 (
        echo ✓ Java installed successfully via Chocolatey
        goto :refresh_path
    ) else (
        echo ✗ Chocolatey installation failed
        goto :manual_install
    )
) else (
    echo Chocolatey not available, proceeding with manual installation guide
    goto :manual_install
)

:manual_install
echo.
echo Please install Java manually:
echo 1. Download Java JDK from: https://adoptium.net/
echo 2. Run the installer
echo 3. Add Java to your system PATH
echo 4. Restart this script
echo.
echo After installing Java, run this script again.
pause
exit /b 1

:refresh_path
echo Refreshing environment variables...
call refreshenv >nul 2>&1

:compile
echo.
echo Compiling Restaurant Management System...

:: Compile the simple version first
echo Compiling SimpleRestaurantApp.java...
javac -encoding UTF-8 SimpleRestaurantApp.java
if %errorlevel% neq 0 (
    echo ✗ Compilation failed for SimpleRestaurantApp.java
    echo Please check the error messages above
    pause
    exit /b 1
)
echo ✓ SimpleRestaurantApp.java compiled successfully

:: Try to compile the full version if files exist
if exist "src\main\java\com\restaurant\FoodOrderingApp.java" (
    echo Compiling full system...
    javac -encoding UTF-8 -cp "src" src\main\java\com\restaurant\FoodOrderingApp.java
    if %errorlevel% equ 0 (
        echo ✓ Full system compiled successfully
    ) else (
        echo ⚠ Full system compilation failed, but simple version is ready
    )
)

echo.
echo ========================================
echo Setup Complete!
echo ========================================
echo.
echo Available applications:
echo 1. SimpleRestaurantApp - Standalone version (recommended)
echo 2. FoodOrderingApp - Full system with database
echo.
echo To run the simple version:
echo   run-simple.bat
echo.
echo To run the full system:
echo   run-restaurant.bat
echo.
echo Login credentials for simple version:
echo Username: admin
echo Password: admin
echo.
echo Press any key to run the simple version now...
pause >nul

:: Run the simple version
echo.
echo Starting Simple Restaurant Management System...
java SimpleRestaurantApp 