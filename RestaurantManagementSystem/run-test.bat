@echo off
echo Restaurant Management System - Test Application
echo ===============================================

REM Check if Java is installed
java -version >nul 2>&1
if errorlevel 1 (
    echo Error: Java is not installed or not in PATH
    pause
    exit /b 1
)

echo Java found! Compiling TestApp.java...

REM Compile the Java file
javac TestApp.java

if errorlevel 1 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Compilation successful!
echo Running the test application...
echo.

REM Run the application
java TestApp

pause 