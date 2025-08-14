@echo off
echo Restaurant Management System - Build Script
echo ==========================================

REM Check if Java is installed
java -version >nul 2>&1
if errorlevel 1 (
    echo Error: Java is not installed or not in PATH
    pause
    exit /b 1
)

REM Check if MySQL connector exists
if not exist "mysql-connector-java.jar" (
    echo Warning: mysql-connector-java.jar not found
    echo Please download MySQL Connector/J and place it in this directory
    echo Download from: https://dev.mysql.com/downloads/connector/j/
    pause
)

echo Creating directories...
if not exist "bin" mkdir bin

echo Compiling Java files...
javac -cp ".;mysql-connector-java.jar" -d bin src/main/java/com/restaurant/model/*.java
javac -cp ".;mysql-connector-java.jar;bin" -d bin src/main/java/com/restaurant/dao/*.java
javac -cp ".;mysql-connector-java.jar;bin" -d bin src/main/java/com/restaurant/service/*.java
javac -cp ".;mysql-connector-java.jar;bin" -d bin src/main/java/com/restaurant/ui/*.java

if errorlevel 1 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Compilation successful!
echo.
echo To run the application:
echo java -cp ".;mysql-connector-java.jar;bin" com.restaurant.ui.LoginFrame
echo.
echo Press any key to run the application now...
pause >nul

java -cp ".;mysql-connector-java.jar;bin" com.restaurant.ui.LoginFrame

pause 