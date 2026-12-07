# FinSight

**An intelligent financial management and analytics application built with Java.**

## About the Project

FinSight aims to help individuals and small businesses manage their finances, understand spending patterns, analyze income and expenses, and make better financial decisions.

The long-term goal is to integrate backend development with machine learning to provide intelligent financial insights.

## Current Technology

- Java
- Object-Oriented Programming
- Java Collections Framework
- BigDecimal for monetary calculations
- LocalDate for transaction dates
- Git and GitHub

## Implemented Features

- Transaction model with encapsulated fields
- Income and expense transaction types using enums
- Transaction creation using constructors
- Getters and amount validation
- Multiple transaction storage using ArrayList
- Separate income and expense calculations
- Total transaction count
- Category-wise expense analysis using HashMap
- Automatic aggregation of expenses belonging to the same category
- Category-wise expense summary

## Example Financial Summary

| Metric | Example |
|---|---:|
| Total Income | ₹40,000 |
| Total Expenses | ₹1,400 |
| Food Expenses | ₹1,200 |
| Travel Expenses | ₹200 |
| Net Cash Flow | ₹38,600 |
| Transactions | 4 |

## Planned Features

- Interactive transaction management
- Individual and business account support
- Custom transaction categories
- Monthly financial analysis
- Database integration using PostgreSQL
- Spring Boot REST APIs
- Budget recommendations
- Unusual transaction detection
- Recurring transaction management
- Expense forecasting using Machine Learning

## Project Structure

```text
FinSight/
└── src/
    └── com/
        └── finsight/
            ├── Main.java
            └── model/
                ├── Transaction.java
                └── TransactionType.java
```

## Development Approach

FinSight is being developed incrementally as a learning and portfolio project. Each feature is implemented, reviewed, and tested while building a strong foundation in Java backend development.

**Status:** Initial Java implementation with transaction management and category-wise expense analysis.
