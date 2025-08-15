@echo off
REM Personal Expense Tracker Build and Run Script
REM This script compiles and runs the expense tracker application

echo Building Personal Expense Tracker...
cd /d "%~dp0"

REM Clean and compile the project
echo Running Maven clean compile...
mvn clean compile

if %errorlevel% neq 0 (
    echo Build failed!
    pause
    exit /b 1
)

echo Build successful!
echo.

REM Run the application
echo Starting Expense Tracker Application...
mvn exec:java -Dexec.mainClass="com.expensetracker.ExpenseTrackerMain"

pause
