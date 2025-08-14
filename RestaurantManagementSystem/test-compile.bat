@echo off
echo Restaurant Management System - Test Compilation
echo ==============================================

REM Check if Java is installed
java -version >nul 2>&1
if errorlevel 1 (
    echo Error: Java is not installed or not in PATH
    pause
    exit /b 1
)

echo Creating directories...
if not exist "bin" mkdir bin

echo Cleaning previous compilation...
if exist "bin" rmdir /s /q bin
mkdir bin

echo Compiling test login frame...
javac -cp "src/main/java" -d bin src/main/java/com/restaurant/ui/TestLoginFrame.java

if errorlevel 1 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Compilation successful!
echo.
echo To run the test application:
echo java -cp "bin" com.restaurant.ui.TestLoginFrame
echo.
echo Press any key to run the test application now...
pause >nul

java -cp "bin" com.restaurant.ui.TestLoginFrame

pause 