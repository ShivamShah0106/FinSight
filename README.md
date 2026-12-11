# FinSight — Financial Intelligence System

## Overview

FinSight is a Java-based financial management application designed for individuals and small businesses.

Its goal is to go beyond basic transaction storage by helping users understand their financial activity through income and expense analysis, category-wise breakdowns, monthly reports, and future financial intelligence features.

## Current Features

### 1. Transaction Management
- Add income and expense transactions.
- Store transaction category, amount, description, date, and location.
- Automatically generate transaction IDs.
- Store transactions using Java ArrayList.
- View all recorded transactions.
- Validate transaction type, category, and amount inputs.

### 2. Financial Analysis
- Calculate total income.
- Calculate total expenses.
- Calculate category-wise expenses.
- Calculate category-wise income.
- Calculate net cash flow.

### 3. Monthly Financial Reports
- Select a month and year manually.
- Validate month and year inputs.
- Reject future years and future months in the current year.
- Calculate monthly income and expenses.
- Display monthly category-wise income and expenses.
- Calculate net cash flow.

### 4. Cash Flow Status
FinSight identifies three cash flow states:

- Positive Cash Flow: Income exceeds expenses.
- Negative Cash Flow: Expenses exceed income.
- Balanced Cash Flow: Income equals expenses.

### 5. User-Friendly Console Interaction
- Menu-driven application using Scanner, switch, and while loops.
- Input validation for non-numeric and invalid values.
- Empty-state messages when no transactions are available.
- Continuous menu operation until the user exits.

## Technology Stack

### Currently Used
- Java
- Object-Oriented Programming
- ArrayList
- HashMap
- BigDecimal
- LocalDate and Year
- Java Collections Framework
- IntelliJ IDEA
- Git and GitHub

### Planned
- Maven
- PostgreSQL
- JDBC
- Spring Framework
- Spring Boot
- REST APIs
- Python for Machine Learning
- FastAPI for ML service integration

## Project Structure

```text
FinSight/
│
├── src/
│   └── com/
│       └── finsight/
│           ├── Main.java
│           │
│           ├── model/
│           │   ├── Transaction.java
│           │   └── TransactionType.java
│           │
│           ├── service/
│           │   └── FinancialAnalyzer.java
│           │
│           └── test/
│               └── FinancialAnalyzerTest.java
│
├── README.md
└── .gitignore
```

Note: The test package currently contains temporary manual testing code and is not yet a permanent automated test suite.

## Current Architecture

### Model Layer
Responsible for representing transaction data.

- Transaction
- TransactionType

### Service Layer
FinancialAnalyzer handles financial calculations and returns results to the application layer.

Implemented methods include:

- calculateTotalIncome()
- calculateTotalExpenses()
- calculateCategoryExpenses()
- calculateMonthlyExpenses()
- calculateMonthlyCategoryExpenses()
- calculateMonthlyIncome()
- calculateMonthlyCategoryIncome()

### Application Layer
Main.java handles:

- Console interaction
- Menu navigation
- User input
- Input validation
- Calling service methods
- Displaying financial reports

The application follows separation of concerns by keeping financial calculations inside FinancialAnalyzer rather than placing them directly in Main.java.

## Engineering Concepts Practised

- Encapsulation
- Constructors and getters
- Enums and type safety
- ArrayList and generics
- HashMap and getOrDefault()
- BigDecimal for financial calculations
- LocalDate and Year
- Separation of Concerns
- Service-layer design
- Input validation
- Manual testing and debugging
- Git version control

## Testing Progress

The following scenarios have been tested:

- Empty transaction list.
- Income-only transactions.
- Mixed income and expense transactions.
- Category-wise aggregation.
- Monthly income and expense calculations.
- Invalid numeric input.
- Non-positive transaction amounts.
- Viewing transactions.
- Positive cash flow.
- Negative cash flow.
- Zero-transaction monthly report.

All tested scenarios produced the expected results.

## Future Development Roadmap

### Core Backend Development
- Improve input and exception handling.
- Normalize transaction categories.
- Introduce Maven.
- Integrate PostgreSQL.
- Implement JDBC and database persistence.
- Develop Spring Boot REST APIs.
- Implement user registration and authentication.
- Support individual and business account types.
- Introduce custom categories.

### Financial Intelligence
- Month-over-month spending comparisons.
- Budget and spending-limit management.
- Unusual transaction detection.
- Expense forecasting.
- Explainable financial insights.

### Machine Learning Integration
- Develop predictive financial models using Python.
- Integrate ML services with the Java backend.
- Explore anomaly detection and expense prediction.

### Deferred Enhancements
- Recurring transactions.
- Travel finance management.
- Additional advanced financial analytics.

## Project Status

**Current milestone: Interactive Financial Management and Monthly Reporting**

FinSight currently supports transaction creation, transaction viewing, income and expense summaries, and interactive monthly financial reports.

The project is being developed incrementally, with emphasis on understanding engineering decisions, writing maintainable code, and testing functionality before moving forward.

---

*FinSight — Turning financial data into meaningful insights.*