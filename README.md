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
- Validate transaction amounts.
- Store transactions using Java's `ArrayList`.

### Individual Financial Analysis
- Calculate total income.
- Calculate total expenses.
- Perform category-wise expense analysis.
- Generate monthly income and expense reports.
- Calculate monthly net cash flow.
- Display category-wise monthly income and expenses.

### Business Financial Analysis
- Calculate total business revenue.
- Calculate total business expenses using the existing expense-analysis functionality.
- Calculate net profit.
- Perform category-wise revenue analysis.
- Calculate monthly revenue.
- Perform category-wise monthly revenue analysis.
- Calculate monthly net profit.

**Note:** Business analysis methods have been implemented in the service layer. Integration with the console menu and runtime testing are pending.

## Technology Stack

### Currently Used
- Java
- Object-Oriented Programming
- Java Collections Framework
- ArrayList and HashMap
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
│           │   └── TransactionType.java
│           └── service/
│               └── FinancialAnalyzer.java
├── README.md
└── .gitignore
```

## Architecture

- **Model Layer:** Represents financial transactions and transaction types.
- **Service Layer:** Contains financial calculation and analysis logic.
- **Main Application:** Handles console interaction and invokes the service layer.

## Upcoming Work

- Integrate individual and business account selection.
- Introduce separate menus and transaction options based on account type.
- Improve input validation and exception handling.
- Add custom transaction categories.
- Integrate PostgreSQL for persistent storage.
- Introduce Maven for dependency management.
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

**Current milestone:** Individual Financial Analysis and Business Revenue/Profit Analysis.

FinSight is an actively developing learning and portfolio project. The focus is on understanding the engineering behind each feature rather than rushing towards a finished application.