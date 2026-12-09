# FinSight — Personal & Business Financial Intelligence

FinSight is a Java-based financial management application designed to help individuals and small businesses manage transactions, understand their financial activity, and gain useful insights into their income and expenses.

The project is being developed incrementally, with a focus on clean backend architecture, accurate financial calculations, and practical software engineering principles.

## Current Features

### 1. Transaction Management
- Create income and expense transactions.
- Store transaction details:
    - Automatically generated transaction ID
    - Transaction type
    - Category
    - Amount
    - Description
    - Transaction date
    - Location
- Store transactions using Java `ArrayList`.
- Validate that transaction categories are not empty.
- Validate that transaction amounts are greater than zero.

### 2. Financial Analysis
- Calculate total income.
- Calculate total expenses.
- Calculate category-wise expenses.
- Calculate monthly income and expenses.
- Calculate monthly category-wise income and expenses.
- Use `BigDecimal` for accurate monetary calculations.

### 3. Interactive Console Application
- Interactive menu using `Scanner`.
- Menu navigation using `while` and `switch`.
- Select income or expense using the `TransactionType` enum.
- Enter transaction details through user input.
- Automatically generate transaction IDs.

**Note:** The interactive Add Transaction workflow is implemented. Other menu options are planned but are not yet implemented.

## Technology Stack

### Currently Used
- Java
- Object-Oriented Programming
- Java Collections Framework (`ArrayList`, `HashMap`)
- `BigDecimal` for financial calculations
- `LocalDate` for transaction dates
- Java Enums
- IntelliJ IDEA

### Planned
- Maven
- PostgreSQL
- JDBC
- Spring Framework
- Spring Boot
- REST APIs
- Spring Data JPA
- Python-based Machine Learning integration

## Project Structure

```text
FinSight/
└── src/
    └── com/
        └── finsight/
            ├── Main.java
            ├── model/
            │   ├── Transaction.java
            │   └── TransactionType.java
            └── service/
                └── FinancialAnalyzer.java
```

The exact folder layout may evolve as the project moves toward Maven and Spring Boot.

## Current Architecture

FinSight follows a basic separation of responsibilities:

- **Model layer:** Represents financial transactions and their properties.
- **Service layer:** Contains financial calculation and analysis logic.
- **Application layer:** Handles user interaction and coordinates application operations.

The `FinancialAnalyzer` returns calculated results rather than printing them directly, keeping business logic separate from presentation.

## Engineering Principles

The project emphasizes:

- Encapsulation and object-oriented design.
- Separation of concerns.
- Appropriate use of Java collections.
- Accurate monetary calculations.
- Input validation.
- Reusable service methods.
- Incremental implementation and testing.

## Future Development

Planned core improvements include:

- View all transactions.
- Display total income and expenses through the interactive menu.
- Generate monthly financial reports.
- Improve input and exception handling.
- Add persistent storage using PostgreSQL.
- Build REST APIs using Spring Boot.
- Add authentication and individual/business account support.
- Introduce budgeting, spending insights, unusual transaction detection, and expense forecasting.
- Integrate machine learning for predictive financial analysis.

Additional ideas, such as recurring transactions and travel expense management, are deferred until the core financial management objectives are completed.

## Project Status

**Current milestone: Day 7 — Interactive Add Transaction workflow**

The transaction model, financial analysis service, monthly calculations, and interactive transaction-entry workflow have been implemented progressively.

This project is actively under development. Features listed under Future Development are not yet implemented.