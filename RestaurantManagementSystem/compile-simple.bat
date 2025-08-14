@echo off
echo Simple Restaurant Management System Compilation
echo ==============================================

REM Check if Java is installed
java -version >nul 2>&1
if errorlevel 1 (
    echo Error: Java is not installed or not in PATH
    pause
    exit /b 1
)

echo Java found!

REM Create bin directory
if not exist "bin" mkdir bin

echo Compiling SimpleTest.java...
javac -d bin SimpleTest.java
if errorlevel 1 (
    echo Error compiling SimpleTest.java!
    pause
    exit /b 1
)

echo Compiling SimpleLoginFrame.java...
javac -cp "src/main/java" -d bin src/main/java/com/restaurant/ui/SimpleLoginFrame.java
if errorlevel 1 (
    echo Error compiling SimpleLoginFrame.java!
    pause
    exit /b 1
)

echo.
echo Compilation successful!
echo.
echo Choose what to run:
echo 1. SimpleTest (basic test)
echo 2. SimpleLoginFrame (login interface)
echo.
set /p choice="Enter your choice (1 or 2): "

if "%choice%"=="1" (
    echo Running SimpleTest...
    java -cp bin SimpleTest
) else if "%choice%"=="2" (
    echo Running SimpleLoginFrame...
    java -cp bin com.restaurant.ui.SimpleLoginFrame
) else (
    echo Invalid choice!
)

pause 