# FinSight

**A Java-based financial management and analysis application for individuals and small businesses.**

## Overview

FinSight aims to help individuals and small businesses manage their financial transactions and understand their financial activity through meaningful analysis.

The project is being developed incrementally, beginning with Core Java and gradually moving towards database integration, backend APIs, and intelligent financial insights.

## Current Features

### Transaction Management

- Create income, revenue, and expense transactions.
- Store transaction details, including category, amount, description, date, and location.
- Generate unique transaction IDs.
- Find and view individual transactions using their unique IDs.
- Update existing transaction details, including transaction type, category, amount, description, date, and location.
- Validate transaction amounts.
- Store transactions using Java's `ArrayList`.
- Support individual and business account types.

### Individual Financial Analysis

- Calculate total income.
- Calculate total expenses.
- Perform category-wise expense analysis.
- Generate monthly income and expense reports.
- Calculate monthly net cash flow.
- Display category-wise monthly income and expenses.

### Business Financial Analysis

- Calculate total business revenue.
- Calculate total other income.
- Calculate total business expenses.
- Calculate net profit or loss, including other income.
- Perform category-wise revenue analysis.
- Generate monthly business financial reports.
- Display monthly revenue, other income, and expenses.
- Perform category-wise monthly revenue, other income, and expense analysis.
- Identify profitable, loss-making, and break-even periods.

### User Management – Initial Implementation

- Created a `User` model to represent individual and business users.
- Added user attributes, including user ID, name, email, password hash, phone number, and user type.
- Implemented getters and setters with basic field validation.
- Introduced the `UserRepository` interface to define user persistence operations.
- Created the initial `JdbcUserRepository` structure for JDBC-based database operations.

*Note: User registration, authentication, and actual database persistence are still under development.*

### Database Integration

- Configure Maven for project and dependency management.
- Integrate the PostgreSQL JDBC driver.
- Create a PostgreSQL database and schema.
- Design the initial users table with appropriate constraints.
- Configure database credentials using environment variables.
- Establish and verify a successful Java-to-PostgreSQL connection using JDBC.

### Console Application

- Select an account type: Individual or Business.
- Provide separate dashboards for individual and business users.
- Support transaction creation, searching, updating, and financial analysis through menu-driven interaction.
- Validate menu selections and user inputs.
- Display appropriate messages when no transactions are available.

## Technology Stack

### Currently Used

- Java (JDK 26)
- Object-Oriented Programming
- Java Collections Framework
- ArrayList and HashMap
- Java Streams and Lambda Expressions
- BigDecimal for monetary calculations
- LocalDate and Year for date-based analysis
- Maven for dependency management
- PostgreSQL
- JDBC and PostgreSQL JDBC Driver
- IntelliJ IDEA
- Git and GitHub

### Planned

- JDBC-based database operations and persistent storage
- Spring Framework
- Spring Boot
- REST APIs
- Python for machine learning
- FastAPI for ML service integration

## Project Structure

```text
FinSight/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── finsight/
│                   ├── Main.java
│                   ├── config/
│                   │   └── DatabaseConnection.java
│                   ├── model/
│                   │   ├── Transaction.java
│                   │   ├── TransactionType.java
│                   │   ├── User.java
│                   │   └── UserType.java
│                   ├── repository/
│                   │   ├── UserRepository.java
│                   │   └── JdbcUserRepository.java
│                   └── service/
│                       └── FinancialAnalyzer.java
├── pom.xml
├── README.md
└── .gitignore
```

## Database Configuration

FinSight uses PostgreSQL as its relational database.

The database connection is configured through environment variables:

- `FINSIGHT_DB_URL`
- `FINSIGHT_DB_USER`
- `FINSIGHT_DB_PASSWORD`

The application reads these values using Java's `System.getenv()` method rather than hardcoding database credentials.

The PostgreSQL JDBC driver is managed through Maven.

The initial database setup, users table creation, and Java-to-PostgreSQL connection have been completed.

**Note:** JDBC-based CRUD operations, user persistence, and transaction persistence are still under development.

## Architecture

- **Model Layer:** Represents application entities, including users and financial transactions.
- **Repository Layer:** Defines database operations through repository interfaces and provides JDBC-based implementations.
- **Service Layer:** Contains financial calculation and analysis logic.
- **Configuration Layer:** Manages database connection configuration and JDBC connectivity.
- **Main Application:** Handles console interaction, account selection, menu navigation, and application flow.

## Upcoming Work

- Implement user persistence using JDBC.
- Retrieve database-generated user IDs and associate them with Java user objects.
- Implement user registration and authentication.
- Introduce a complete repository/DAO layer for database interactions.
- Persist financial transactions in PostgreSQL.
- Connect authenticated users with their respective dashboards.
- Associate transactions with their corresponding users.
- Improve input validation and exception handling.
- Introduce custom transaction categories.
- Develop month-over-month financial comparisons.
- Introduce budgeting and spending-limit features.
- Explore unusual transaction detection and expense forecasting.

## Future Enhancements

- Build backend APIs using Spring Boot.
- Recurring transaction management.
- Travel finance and trip-budget management.
- Machine learning-based financial insights.
- Integrate Python-based ML services using FastAPI.
- Deployment and production-readiness improvements.

## Project Status

**Current milestone:** Individual and Business Financial Management and Analysis through a Java Console Application, with Maven configuration, initial PostgreSQL JDBC connectivity, and the foundational user management and repository structure established.

FinSight is an actively developing learning and portfolio project. The focus is on understanding the engineering behind each feature rather than rushing towards a finished application.