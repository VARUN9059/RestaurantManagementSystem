@echo off
echo Restaurant Management System - Complete Application
echo =================================================

REM Check if Java is installed
java -version >nul 2>&1
if errorlevel 1 (
    echo Error: Java is not installed or not in PATH
    pause
    exit /b 1
)

echo Java found! Compiling RestaurantApp.java...

REM Compile the Java file
javac RestaurantApp.java

if errorlevel 1 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Compilation successful!
echo Running the Restaurant Management System...
echo.
echo Features available:
echo - Login/Register
echo - Browse menu categories (Biryani, Cakes, Cool Drinks, etc.)
echo - Add items to cart
echo - Place orders with table selection
echo - Book tables with date/time
echo - Search items
echo - Payment processing
echo.

REM Run the application
java RestaurantApp

pause 