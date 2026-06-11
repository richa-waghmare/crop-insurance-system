@echo off
REM PMFBY Crop Insurance - Installation Script for Windows
REM This script automates the setup process

setlocal enabledelayedexpansion

echo ================================
echo PMFBY Crop Insurance Setup
echo ================================
echo.

REM Check Java
echo Checking Java...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java not found. Please install Java 11 or higher.
    pause
    exit /b 1
)
echo OK: Java found

REM Check Maven
echo Checking Maven...
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Maven not found. Please install Maven 3.6 or higher.
    pause
    exit /b 1
)
echo OK: Maven found

REM Check MySQL
echo Checking MySQL...
mysql --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: MySQL not found. Please install MySQL 8.0 or higher.
    pause
    exit /b 1
)
echo OK: MySQL found

echo.
echo Step 1: Building project...
call mvn clean package

if exist "target\crop-insurance.war" (
    echo OK: Build successful
) else (
    echo ERROR: Build failed
    pause
    exit /b 1
)

echo.
echo Step 2: Database setup...
set /p MYSQL_PASS="Enter MySQL root password: "

mysql -u root -p%MYSQL_PASS% < database\schema.sql

if %errorlevel% equ 0 (
    echo OK: Database schema created
) else (
    echo ERROR: Database creation failed
    pause
    exit /b 1
)

echo.
echo Step 3: Load sample data (optional)?
set /p LOAD_SAMPLE="Load sample data? (y/n): "

if /i "%LOAD_SAMPLE%"=="y" (
    mysql -u root -p%MYSQL_PASS% < database\sample-data.sql
    echo OK: Sample data loaded
)

echo.
echo Step 4: Deployment
if "%CATALINA_HOME%"=="" (
    set /p CATALINA_HOME="Enter Tomcat installation path: "
)

if not exist "%CATALINA_HOME%" (
    echo ERROR: Tomcat directory not found: %CATALINA_HOME%
    pause
    exit /b 1
)

copy target\crop-insurance.war "%CATALINA_HOME%\webapps\"

if %errorlevel% equ 0 (
    echo OK: WAR file copied to Tomcat
) else (
    echo ERROR: Failed to copy WAR file
    pause
    exit /b 1
)

echo.
echo ================================
echo Installation Complete!
echo ================================
echo.
echo Next steps:
echo 1. Start Tomcat: %CATALINA_HOME%\bin\startup.bat
echo 2. Open browser: http://localhost:8080/crop-insurance
echo 3. See README.md for detailed documentation
echo.
pause
