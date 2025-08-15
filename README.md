# Personal Expense Tracker

A Java Swing-based desktop application for tracking personal expenses with MySQL database support.

## Features
- User authentication (login/register)
- Add, view, and manage expenses
- Dashboard with expense overview
- Database persistence with MySQL

## Prerequisites
- Java 8 or higher
- MySQL Server
- Maven 3.x

## Database Setup
1. Create a MySQL database named `expense_db`
2. Run the SQL script in `src/main/resources/expense_tracker.sql` to create tables
3. Update database connection details in `DBConnection.java` if needed

## Build and Run

### Using Maven (Recommended)
```bash
# Clean and compile
mvn clean compile

# Run the application
mvn exec:java -Dexec.mainClass="com.expensetracker.ExpenseTrackerMain"

# Build JAR file
mvn clean package
```

### Using Windows Batch Script
Double-click `build-and-run.bat` to automatically build and run the application.

### Manual Compilation (Not Recommended)
If you prefer manual compilation, use:
```bash
cd expense-tracker/src/main/java
javac -cp ".;path/to/mysql-connector-java.jar" com/expensetracker/*.java com/expensetracker/*/*.java
java -cp ".;path/to/mysql-connector-java.jar" com.expensetracker.ExpenseTrackerMain
```

## Project Structure
```
expense-tracker/
├── src/main/java/com/expensetracker/
│   ├── ExpenseTrackerMain.java      # Main entry point
│   ├── PersonalExpenseTracker.java  # Alternative main class
│   ├── db/
│   │   └── DBConnection.java        # Database connectivity
│   ├── model/
│   │   ├── Expense.java            # Expense entity
│   │   └── User.java               # User entity
│   └── ui/
│       ├── LoginFrame.java         # Login window
│       ├── DashboardFrame.java     # Main dashboard
│       └── ExpenseForm.java        # Add expense form
├── src/main/resources/
│   └── expense_tracker.sql         # Database schema
├── pom.xml                         # Maven configuration
└── build-and-run.bat               # Windows build script
```

## Troubleshooting

### Compilation Errors
- Ensure all dependencies are downloaded: `mvn clean install`
- Check Java version compatibility (requires Java 8+)
- Verify MySQL server is running and accessible

### Database Connection Issues
- Update connection string in `DBConnection.java`
- Ensure MySQL user has proper permissions
- Check firewall settings

### Missing Dependencies
- Run `mvn clean install` to download all required dependencies
- Ensure Maven is properly configured in your system PATH
