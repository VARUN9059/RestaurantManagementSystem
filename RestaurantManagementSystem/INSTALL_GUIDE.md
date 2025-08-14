# Restaurant Management System - Installation Guide

## Prerequisites

### 1. Java Development Kit (JDK)
You need Java JDK 8 or higher installed on your system.

#### Windows Installation:
1. Download JDK from: https://adoptium.net/ or https://www.oracle.com/java/technologies/downloads/
2. Run the installer and follow the setup wizard
3. Add Java to your system PATH:
   - Open System Properties → Advanced → Environment Variables
   - Add `C:\Program Files\Java\jdk-version\bin` to the PATH variable
4. Verify installation by opening Command Prompt and typing: `java -version`

#### Alternative: Use Chocolatey (if installed)
```powershell
choco install openjdk
```

### 2. Database (Optional)
For full functionality, you can install MySQL or use the included SQLite version.

## Quick Start

### Option 1: Simple Standalone Version (Recommended for first-time users)
1. Navigate to the project directory
2. Run: `compile-simple.bat`
3. Run: `simple-test.bat`

### Option 2: Full System with Database
1. Set up the database using `database.sql`
2. Run: `compile.bat`
3. Run: `run-restaurant.bat`

## Troubleshooting

### Java not found:
- Ensure Java is installed and in PATH
- Try running: `java -version` in Command Prompt
- If not found, reinstall Java and restart your computer

### Compilation errors:
- Make sure you're in the correct directory
- Check that all source files are present
- Try running the simple version first

### Database connection issues:
- Verify database server is running
- Check connection parameters in DatabaseConnection.java
- Use the standalone version which doesn't require a database

## System Requirements
- Windows 10/11
- Java JDK 8 or higher
- 4GB RAM minimum
- 500MB free disk space

## Features Available
- User login/registration
- Menu management
- Order processing
- Table booking
- Payment simulation
- Order history
- Search functionality 