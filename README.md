# FinSight — Financial Intelligence System

FinSight is a Java-based financial management project designed to help individuals and small businesses manage transactions, understand their financial activities, and eventually gain intelligent insights through data analysis and machine learning.

The project is being developed incrementally, focusing on clean code, backend engineering principles, and practical implementation.

## Current Features

- Transaction management using Java objects.
- Support for income and expense transactions.
- Transaction categorization.
- Financial calculations using `BigDecimal`.
- Total income calculation.
- Total expense calculation.
- Category-wise expense analysis using `HashMap`.
- Transaction storage using `ArrayList`.
- Separate financial analysis service using `FinancialAnalyzer`.
- Optional transaction location information.

## Technology Stack

**Currently implemented:**
- Java
- Object-Oriented Programming
- Java Collections Framework
- `BigDecimal`
- `LocalDate`
- Java Enums

**Planned technologies:**
- Maven
- Spring Boot
- PostgreSQL
- Spring Data JPA
- Python and Machine Learning
- REST APIs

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

## Current Architecture

### Model Layer
- `Transaction.java`: Represents a financial transaction.
- `TransactionType.java`: Defines the transaction types `INCOME` and `EXPENSE`.

### Service Layer
- `FinancialAnalyzer.java`: Handles financial calculations independently of application display logic.

Current service methods:
- `calculateTotalIncome()`
- `calculateTotalExpenses()`
- `calculateCategoryExpenses()`

### Main Application
- `Main.java`: Creates sample transactions, coordinates the analyzer, and displays the results.

## Sample Financial Summary

Using the current sample transactions:

| Metric | Result |
|---|---:|
| Total Income | ₹40,000 |
| Total Expenses | ₹1,400 |
| Food Expenses | ₹1,200 |
| Travel Expenses | ₹200 |
| Total Transactions | 4 |

## Engineering Principles Practiced

- Encapsulation
- Separation of Concerns
- Single Responsibility Principle
- Programming to Interfaces
- Type Safety with Enums
- Appropriate use of Java Collections
- Financial precision with `BigDecimal`

## Future Development

Planned features include:

- Interactive transaction entry.
- Persistent transaction storage using PostgreSQL.
- Individual and business account support.
- Custom transaction categories.
- Monthly financial reports.
- Budget management and spending limits.
- Unusual transaction detection.
- Expense forecasting using Machine Learning.
- Recurring transaction support.
- REST API development using Spring Boot.

## Development Approach

FinSight is being built step by step alongside Java backend learning. Each milestone focuses on understanding concepts, implementing features, testing functionality, and making deliberate engineering decisions.

**Project Status:** Early Development — Core Java Foundation

More features and documentation will be added as development progresses.