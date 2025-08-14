@echo off
echo ========================================
echo    Food Ordering System Compilation
echo ========================================
echo.

REM Check if Java is installed
java -version >nul 2>&1
if errorlevel 1 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 8 or higher and try again
    pause
    exit /b 1
)

echo Java version:
java -version
echo.

REM Create bin directory if it doesn't exist
if not exist "bin" mkdir bin

echo Compiling Java files...
echo.

REM Compile model classes
echo Compiling model classes...
javac -cp "src/main/java" -d bin src/main/java/com/restaurant/model/*.java
if errorlevel 1 (
    echo ERROR: Failed to compile model classes
    pause
    exit /b 1
)

REM Compile DAO classes
echo Compiling DAO classes...
javac -cp "src/main/java;bin" -d bin src/main/java/com/restaurant/dao/*.java
if errorlevel 1 (
    echo ERROR: Failed to compile DAO classes
    pause
    exit /b 1
)

REM Compile service classes
echo Compiling service classes...
javac -cp "src/main/java;bin" -d bin src/main/java/com/restaurant/service/*.java
if errorlevel 1 (
    echo ERROR: Failed to compile service classes
    pause
    exit /b 1
)

REM Compile UI classes
echo Compiling UI classes...
javac -cp "src/main/java;bin" -d bin src/main/java/com/restaurant/ui/*.java
if errorlevel 1 (
    echo ERROR: Failed to compile UI classes
    pause
    exit /b 1
)

REM Compile main application class
echo Compiling main application...
javac -cp "src/main/java;bin" -d bin src/main/java/com/restaurant/FoodOrderingApp.java
if errorlevel 1 (
    echo ERROR: Failed to compile main application
    pause
    exit /b 1
)

echo.
echo ========================================
echo    Compilation completed successfully!
echo ========================================
echo.

REM Check if MySQL connector is available
if exist "mysql-connector-java.jar" (
    echo MySQL connector found. Running with database support...
    echo.
    echo Starting Food Ordering System...
    java -cp "bin;mysql-connector-java.jar" com.restaurant.FoodOrderingApp
) else (
    echo WARNING: mysql-connector-java.jar not found
    echo Running without database support (demo mode)...
    echo.
    echo To enable full functionality:
    echo 1. Download MySQL Connector/J from: https://dev.mysql.com/downloads/connector/j/
    echo 2. Place mysql-connector-java.jar in this directory
    echo 3. Set up the database using database.sql
    echo.
    echo Starting Food Ordering System in demo mode...
    java -cp "bin" com.restaurant.FoodOrderingApp
)

echo.
echo Application closed.
pause 