Write-Host "Restaurant Management System - PowerShell Compilation Script" -ForegroundColor Green
Write-Host "=========================================================" -ForegroundColor Green

# Check if Java is installed
try {
    $javaVersion = java -version 2>&1
    Write-Host "Java found: $($javaVersion[0])" -ForegroundColor Green
} catch {
    Write-Host "Error: Java is not installed or not in PATH" -ForegroundColor Red
    Read-Host "Press Enter to exit"
    exit 1
}

# Check if MySQL connector exists
$mysqlConnector = "mysql-connector-java.jar"
if (Test-Path $mysqlConnector) {
    Write-Host "MySQL connector found: $mysqlConnector" -ForegroundColor Green
    $mysqlCP = $mysqlConnector
} else {
    Write-Host "Warning: $mysqlConnector not found" -ForegroundColor Yellow
    Write-Host "Please download MySQL Connector/J and place it in this directory" -ForegroundColor Yellow
    Write-Host "Download from: https://dev.mysql.com/downloads/connector/j/" -ForegroundColor Yellow
    Write-Host "For now, we'll compile without the MySQL driver for testing..." -ForegroundColor Yellow
    $mysqlCP = ""
}

# Create directories
Write-Host "Creating directories..." -ForegroundColor Cyan
if (Test-Path "bin") {
    Remove-Item -Recurse -Force "bin"
}
New-Item -ItemType Directory -Name "bin" | Out-Null

Write-Host "Compiling Java files..." -ForegroundColor Cyan

# Compile model classes first
Write-Host "Compiling model classes..." -ForegroundColor Yellow
javac -cp "src/main/java" -d bin src/main/java/com/restaurant/model/*.java
if ($LASTEXITCODE -ne 0) {
    Write-Host "Error compiling model classes!" -ForegroundColor Red
    Read-Host "Press Enter to exit"
    exit 1
}

# Compile DAO classes
Write-Host "Compiling DAO classes..." -ForegroundColor Yellow
javac -cp "src/main/java;bin" -d bin src/main/java/com/restaurant/dao/*.java
if ($LASTEXITCODE -ne 0) {
    Write-Host "Error compiling DAO classes!" -ForegroundColor Red
    Read-Host "Press Enter to exit"
    exit 1
}

# Compile service classes
Write-Host "Compiling service classes..." -ForegroundColor Yellow
javac -cp "src/main/java;bin" -d bin src/main/java/com/restaurant/service/*.java
if ($LASTEXITCODE -ne 0) {
    Write-Host "Error compiling service classes!" -ForegroundColor Red
    Read-Host "Press Enter to exit"
    exit 1
}

# Compile UI classes
Write-Host "Compiling UI classes..." -ForegroundColor Yellow
javac -cp "src/main/java;bin" -d bin src/main/java/com/restaurant/ui/*.java
if ($LASTEXITCODE -ne 0) {
    Write-Host "Error compiling UI classes!" -ForegroundColor Red
    Read-Host "Press Enter to exit"
    exit 1
}

Write-Host ""
Write-Host "Compilation successful!" -ForegroundColor Green
Write-Host ""
Write-Host "To run the application:" -ForegroundColor Cyan
if ($mysqlCP -eq "") {
    Write-Host "java -cp 'bin' com.restaurant.ui.LoginFrame" -ForegroundColor White
} else {
    Write-Host "java -cp 'bin;$mysqlCP' com.restaurant.ui.LoginFrame" -ForegroundColor White
}
Write-Host ""
Write-Host "Press any key to run the application now..." -ForegroundColor Cyan
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")

if ($mysqlCP -eq "") {
    Write-Host "Running without MySQL driver (for testing only)..." -ForegroundColor Yellow
    java -cp "bin" com.restaurant.ui.LoginFrame
} else {
    java -cp "bin;$mysqlCP" com.restaurant.ui.LoginFrame
}

Read-Host "Press Enter to exit" 