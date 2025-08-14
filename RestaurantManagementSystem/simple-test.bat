@echo off
echo Simple Java Test - Restaurant Management System
echo ==============================================

REM Check if Java is installed
java -version >nul 2>&1
if errorlevel 1 (
    echo Error: Java is not installed or not in PATH
    pause
    exit /b 1
)

echo Java found, compiling SimpleTest.java...
javac SimpleTest.java

if errorlevel 1 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Compilation successful!
echo Running the test application...
echo.
java SimpleTest

pause 