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

### Console Application
- Select an account type: Individual or Business.
- Provide separate dashboards for individual and business users.
- Support transaction creation, searching, updating, and financial analysis through menu-driven interaction.
- Validate menu selections and user inputs.
- Display appropriate messages when no transactions are available.

## Technology Stack

### Currently Used
- Java
- Object-Oriented Programming
- Java Collections Framework
- ArrayList and HashMap
- Java Streams and Lambda Expressions
- BigDecimal for monetary calculations
- LocalDate and Year for date-based analysis
- IntelliJ IDEA
- Git and GitHub

### Planned
- Maven
- PostgreSQL
- JDBC
- Spring Framework
- Spring Boot
- REST APIs
- Python for machine learning
- FastAPI for ML service integration

## Project Structure

```text
FinSight/
├── src/
│   └── com/
│       └── finsight/
│           ├── Main.java
│           ├── model/
│           │   ├── Transaction.java
│           │   ├── TransactionType.java
│           │   └── UserType.java
│           └── service/
│               └── FinancialAnalyzer.java
├── README.md
└── .gitignore
```

## Architecture

- **Model Layer:** Represents financial transactions and account/transaction types.
- **Service Layer:** Contains financial calculation and analysis logic.
- **Main Application:** Handles console interaction, account selection, menu navigation, transaction operations, and invokes the service layer.

## Upcoming Work

- Improve input validation and exception handling.
- Introduce custom transaction categories.
- Introduce Maven for dependency management.
- Integrate PostgreSQL for persistent storage.
- Implement database operations using JDBC.
- Build backend APIs using Spring Boot.
- Implement user registration and authentication.
- Develop month-over-month financial comparisons.
- Introduce budgeting and spending-limit features.
- Explore unusual transaction detection and expense forecasting.

## Future Enhancements

- Recurring transaction management.
- Travel finance and trip-budget management.
- Machine learning-based financial insights.
- Deployment and production-readiness improvements.

## Project Status

**Current milestone:** Individual and Business Financial Management and Analysis through a Java Console Application.

FinSight is an actively developing learning and portfolio project. The focus is on understanding the engineering behind each feature rather than rushing towards a finished application.