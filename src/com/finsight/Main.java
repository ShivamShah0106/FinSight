package com.finsight;
import java.util.Scanner;
import com.finsight.model.UserType;
import com.finsight.model.Transaction;
import com.finsight.model.TransactionType;
import com.finsight.service.FinancialAnalyzer;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.time.Year;
import java.util.Map;

public class Main {
    public static int getValidChoice(Scanner sc, int min, int max) {
        while (true) {
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice >= min && choice <= max) {
                return choice;
            }

            System.out.println("Please enter a number between " + min + " and " + max + ".");
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Welcome to FinSight");
        System.out.println("Your financial intelligence journey starts here");
        System.out.println("\nSelect Account Type:");
        System.out.println("1. Individual");
        System.out.println("2. Business");
        System.out.print("Enter your choice: ");

        int accountChoice;

        accountChoice=getValidChoice(sc,1,2);

        UserType userType;

        if (accountChoice == 1) {
            userType = UserType.INDIVIDUAL;
        } else {
            userType = UserType.BUSINESS;
        }
        System.out.println("Selected Account: " + userType);
        int choice = 0;
        ArrayList<Transaction> trans = new ArrayList<>();
        FinancialAnalyzer analyzer = new FinancialAnalyzer();
        if(userType==UserType.INDIVIDUAL) {
            while (choice != 7) {
                System.out.println("\n========================================");
                System.out.println("             FINSIGHT");
                System.out.println("      INDIVIDUAL DASHBOARD");
                System.out.println("========================================");
                System.out.println("1. Add Transactions");
                System.out.println("2. View All Transactions");
                System.out.println("3. View Total Income");
                System.out.println("4. View Total Expenses");
                System.out.println("5. View Monthly Report");
                System.out.println("6. View Transaction by ID");
                System.out.println("7. Exit");
                System.out.print("\nEnter your choice: ");
                choice=getValidChoice(sc,1,7);
                switch (choice) {
                    case 1:
                        int typeChoice;
                        TransactionType type;
                        System.out.println("You selected: Add Transaction");
                        System.out.println("\n----Add Transaction----");
                        System.out.println("Select Transaction Type:");
                        System.out.println("1. Income");
                        System.out.println("2. Expense");
                        System.out.println("\n");
                        System.out.print("Enter choice: ");
                        typeChoice = getValidChoice(sc,1,2);
                        if (typeChoice == 1) {
                            type = TransactionType.INCOME;
                        } else {
                            type = TransactionType.EXPENSE;
                        }
                        String category, description, location;
                        BigDecimal amount;
                        do {
                            System.out.print("Enter Category: ");
                            category = sc.nextLine().trim();
                            if (category.isEmpty()) {
                                System.out.println("Category cannot be empty. Try again!");
                            }
                        } while (category.isEmpty());
                        do {
                            System.out.print("Enter Amount: ");

                            while (!sc.hasNextBigDecimal()) {
                                System.out.println("Invalid input! Please enter a valid amount.");
                                sc.nextLine();
                                System.out.print("Enter Amount: ");
                            }

                            amount = sc.nextBigDecimal();

                            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                                System.out.println("Amount must be greater than zero. Try again!");
                            }

                        } while (amount.compareTo(BigDecimal.ZERO) <= 0);
                        sc.nextLine();
                        System.out.print("Enter Description: ");
                        description = sc.nextLine();
                        System.out.print("Enter transaction date (YYYY-MM-DD): ");
                        LocalDate date = LocalDate.parse(sc.nextLine());
                        System.out.print("Enter Location: ");
                        location = sc.nextLine();

                        Transaction transaction = new Transaction(type, category, amount, description, date, location);
                        trans.add(transaction);
                        System.out.println("Transaction Added Successfully!");
                        System.out.println("Transaction ID: " + transaction.getId());
                        break;

                    case 2:
                        System.out.println("\nYou selected: View All Transactions");
                        if (trans.isEmpty()) {
                            System.out.println("No Transactions Yet!!");
                            System.out.println("You haven't added any transactions.");
                            System.out.println("Start by adding your first transaction to see your financial activity here.");
                        } else {
                            System.out.println("\n========== ALL TRANSACTIONS ==========");
                            for (Transaction t : trans) {
                                System.out.println("\n------------------------------------------");
                                System.out.println("Transaction ID: " + t.getId());
                                System.out.println("Transaction Type: " + t.getType());
                                System.out.println("Transaction Category: " + t.getCategory());
                                System.out.println("Transaction Amount: ₹" + t.getAmount());
                                System.out.println("Description: " + t.getDescription());
                                System.out.println("Transaction Date: " + t.getTransactionDate());
                                System.out.println("Location: " + t.getLocation());
                            }
                        }
                        break;

                    case 3:
                        System.out.println("\nYou selected: View Total Income");
                        System.out.println("\n========== INCOME SUMMARY ==========");
                        System.out.println("Total Income : ₹" + analyzer.calculateTotalIncome(trans));
                        System.out.println("=====================================");
                        break;

                    case 4:
                        System.out.println("You selected: View Total Expenses");
                        System.out.println("\n========== EXPENSE SUMMARY ==========");
                        System.out.println("Total Expenses : ₹" + analyzer.calculateTotalExpenses(trans));
                        System.out.println("=====================================");
                        break;

                    case 5:
                        int year, month;
                        int currentYear = Year.now().getValue();
                        int currentMonth = LocalDate.now().getMonthValue();
                        System.out.println("You selected: View Monthly Report");
                        System.out.println("\n========== MONTHLY REPORT ==========");
                        do {
                            System.out.println("Enter Year: ");
                            while (!sc.hasNextInt()) {
                                System.out.println("Invalid year! Select correct year.");
                                sc.nextLine();
                                System.out.println("Enter Year: ");
                            }
                            year = sc.nextInt();
                            if (year < 1 || year > currentYear) {
                                System.out.println("Invalid year! Monthly reports are only available up to the current year.");
                            }
                        } while (year < 1 || year > currentYear);
                        do {
                            System.out.print("Enter Month (1-12): ");
                            while (!sc.hasNextInt()) {
                                System.out.println("Invalid input! Enter a number.");
                                sc.nextLine();
                                System.out.print("Enter Month (1-12): ");
                            }
                            month = sc.nextInt();
                            if (month < 1 || month > 12) {
                                System.out.println("Invalid month! Select between 1 and 12.");
                            }
                            if (year == currentYear && month > currentMonth) {
                                System.out.println("Future month selected! Please select the current month or a past month.");
                            }
                        } while (month < 1 || month > 12 || (year == currentYear && month > currentMonth));
                        BigDecimal totalMonthlyIncome = analyzer.calculateMonthlyIncome(trans, month, year);
                        BigDecimal totalMonthlyExpenses = analyzer.calculateMonthlyExpenses(trans, month, year);
                        BigDecimal netCashFlow = totalMonthlyIncome.subtract(totalMonthlyExpenses);
                        Map<String, BigDecimal> monthlyCategoryIncome = analyzer.calculateMonthlyCategoryIncome(trans, month, year);
                        Map<String, BigDecimal> monthlyCategoryExpenses = analyzer.calculateMonthlyCategoryExpenses(trans, month, year);

                        System.out.println("\n========================================");
                        System.out.println("          FINSIGHT MONTHLY REPORT");
                        System.out.println("========================================");

                        System.out.println("Report Period : " + month + "/" + year);

                        System.out.println("\n----------- FINANCIAL SUMMARY -----------");
                        System.out.println("Total Income    : ₹" + totalMonthlyIncome);
                        System.out.println("Total Expenses  : ₹" + totalMonthlyExpenses);
                        System.out.println("----------------------------------------");

                        if (netCashFlow.compareTo(BigDecimal.ZERO) > 0) {
                            System.out.println("Net Cash Flow   : +₹" + netCashFlow);
                            System.out.println("Status          : Positive Cash Flow");
                        } else if (netCashFlow.compareTo(BigDecimal.ZERO) < 0) {
                            System.out.println("Net Cash Flow   : -₹" + netCashFlow.abs());
                            System.out.println("Status          : Negative Cash Flow");
                        } else {
                            System.out.println("Net Cash Flow   : ₹0");
                            System.out.println("Status          : Balanced Cash Flow");
                        }

                        System.out.println("\n----------- INCOME BREAKDOWN ------------");

                        if (monthlyCategoryIncome.isEmpty()) {
                            System.out.println("No income recorded for this month.");
                        } else {
                            for (Map.Entry<String, BigDecimal> entry : monthlyCategoryIncome.entrySet()) {
                                System.out.println(entry.getKey() + " : ₹" + entry.getValue());
                            }
                        }

                        System.out.println("\n---------- EXPENSE BREAKDOWN ------------");

                        if (monthlyCategoryExpenses.isEmpty()) {
                            System.out.println("No expenses recorded for this month.");
                        } else {
                            for (Map.Entry<String, BigDecimal> entry : monthlyCategoryExpenses.entrySet()) {
                                System.out.println(entry.getKey() + " : ₹" + entry.getValue());
                            }
                        }
                        System.out.println("========================================");
                        break;
                    case 6:
                        System.out.println("\nYou selected: View Transaction by ID");
                        System.out.print("Enter Transaction ID: ");

                        while (!sc.hasNextLong()) {
                            System.out.println("Invalid input! Please enter a valid transaction ID.");
                            sc.nextLine();
                            System.out.print("Enter Transaction ID: ");
                        }

                        long id = sc.nextLong();
                        sc.nextLine();

                        Transaction found = analyzer.findTransactionById(trans, id);

                        if (found == null) {
                            System.out.println("Transaction with ID " + id + " not found.");
                        } else {
                            System.out.println("\n========== TRANSACTION DETAILS ==========");
                            System.out.println("Transaction ID: " + found.getId());
                            System.out.println("Transaction Type: " + found.getType());
                            System.out.println("Category: " + found.getCategory());
                            System.out.println("Amount: ₹" + found.getAmount());
                            System.out.println("Description: " + found.getDescription());
                            System.out.println("Date: " + found.getTransactionDate());
                            System.out.println("Location: " + found.getLocation());
                            System.out.println("=========================================");
                        }
                        break;
                    case 7:
                        System.out.println("Thank You!!");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }
            }
        }
        else{
            while(choice!=9) {
                System.out.println("\n========================================");
                System.out.println("             FINSIGHT");
                System.out.println("       BUSINESS DASHBOARD");
                System.out.println("========================================");
                System.out.println("1. Add Transaction");
                System.out.println("2. View All Transactions");
                System.out.println("3. View Total Revenue");
                System.out.println("4. View Total Other Income");
                System.out.println("5. View Total Expenses");
                System.out.println("6. View Net Profit");
                System.out.println("7. View Business Monthly Report");
                System.out.println("8. View Transaction by ID");
                System.out.println("9. Exit");
                System.out.print("\nEnter your choice: ");
                choice=getValidChoice(sc,1,9);
                switch(choice){
                    case 1: {
                        System.out.println("You selected: Add Transaction");
                        System.out.println("\nSelect Transaction Type:");
                        System.out.println("1. Revenue");
                        System.out.println("2. Other Income");
                        System.out.println("3. Expense");
                        System.out.print("\nEnter choice: ");
                        int typeChoice = getValidChoice(sc, 1, 3);

                        TransactionType type;

                        switch (typeChoice) {
                            case 1:
                                type = TransactionType.REVENUE;
                                break;
                            case 2:
                                type = TransactionType.INCOME;
                                break;
                            default:
                                type = TransactionType.EXPENSE;
                        }
                        System.out.println("Transaction Type Selected: " + type);

                        String category;

                        do {
                            System.out.print("Enter Category: ");
                            category = sc.nextLine().trim();

                            if (category.isEmpty()) {
                                System.out.println("Category cannot be empty!");
                            }
                        } while (category.isEmpty());

                        BigDecimal amount;

                        while (true) {
                            System.out.print("Enter Amount: ");

                            if (!sc.hasNextBigDecimal()) {
                                System.out.println("Invalid amount! Please enter a number.");
                                sc.nextLine();
                                continue;
                            }

                            amount = sc.nextBigDecimal();
                            sc.nextLine();

                            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                                System.out.println("Amount must be greater than zero!");
                                continue;
                            }

                            break;
                        }

                        System.out.print("Enter Description: ");
                        String description = sc.nextLine();

                        System.out.print("Enter Date (YYYY-MM-DD): ");
                        LocalDate date = LocalDate.parse(sc.nextLine());

                        System.out.print("Enter Location: ");
                        String location = sc.nextLine();

                        Transaction transaction = new Transaction(
                                type, category, amount, description, date, location
                        );

                        trans.add(transaction);

                        System.out.println("\nTransaction added successfully!");
                        System.out.println("Transaction ID: " + transaction.getId());

                        break;
                    }

                    case 2:
                        System.out.println("You selected: View All Transactions");
                        if (trans.isEmpty()) {
                            System.out.println("\nNo Transactions Yet!!");
                            System.out.println("You haven't added any transactions.");
                            System.out.println("Start by adding your first transaction to see your financial activity here.");
                        } else {
                            System.out.println("\n========== ALL TRANSACTIONS ==========");
                            for (Transaction t : trans) {
                                System.out.println("\n------------------------------------------");
                                System.out.println("Transaction ID: " + t.getId());
                                System.out.println("Transaction Type: " + t.getType());
                                System.out.println("Transaction Category: " + t.getCategory());
                                System.out.println("Transaction Amount: ₹" + t.getAmount());
                                System.out.println("Description: " + t.getDescription());
                                System.out.println("Transaction Date: " + t.getTransactionDate());
                                System.out.println("Location: " + t.getLocation());
                            }
                        }
                        break;
                    case 3:
                        System.out.println("You selected: View Total Revenue");
                        boolean hasRevenue=trans.stream().anyMatch(t->t.getType()==TransactionType.REVENUE);
                        if(!hasRevenue){
                            System.out.println("\nNo Transactions Yet!!");
                            System.out.println("You haven't added any transactions.");
                            System.out.println("Start by adding your first transaction to see your financial activity here.");
                        }
                        else{
                            System.out.println("\n========== REVENUE SUMMARY ==========");
                            System.out.println("Total Revenue: ₹" + analyzer.calculateTotalRevenue(trans));
                            System.out.println("=======================================");
                        }
                        break;
                    case 4:
                        System.out.println("You selected: View Total Other Income");
                        boolean hasOtherIncome=trans.stream().anyMatch(t->t.getType()==TransactionType.INCOME);
                        if (!hasOtherIncome) {
                            System.out.println("\nNo Other Income Recorded Yet!");
                            System.out.println("You haven't added any other income transactions.");
                            System.out.println("Add your first other income transaction to see it here.");
                        } else {
                            System.out.println("\n========== OTHER INCOME SUMMARY ==========");
                            System.out.println("Total Other Income: ₹" + analyzer.calculateTotalIncome(trans));
                            System.out.println("==========================================");
                        }
                        break;
                    case 5:
                        System.out.println("You selected: View Total Expenses");
                        boolean hasOtherExpenses=trans.stream().anyMatch(t->t.getType()==TransactionType.EXPENSE);
                        if(!hasOtherExpenses){
                            System.out.println("\nNo Expenses Recorded Yet!");
                            System.out.println("You haven't added any expense transactions.");
                            System.out.println("Add your first expense transaction to see your business expenses here.");
                        }
                        else{
                            System.out.println("\n========== TOTAL EXPENSES ==========");
                            System.out.println("Total Expenses: ₹" + analyzer.calculateTotalExpenses(trans));
                            System.out.println("=======================================");
                        }
                        break;
                    case 6:
                        System.out.println("You selected: View Net Profit");
                        boolean hasFinancialData=trans.stream().anyMatch(t->t.getType()==TransactionType.INCOME|| t.getType()==TransactionType.EXPENSE|| t.getType()==TransactionType.REVENUE);
                        if(!hasFinancialData){
                            System.out.println("\nNo Financial Data Available Yet!");
                            System.out.println("Add your first business transaction to calculate net profit.");
                        }
                        else{
                            BigDecimal netProfit = analyzer.calculateNetProfit(trans);

                            System.out.println("\n========== BUSINESS PROFIT SUMMARY ==========");
                            if (netProfit.compareTo(BigDecimal.ZERO) > 0) {
                                System.out.println("Net Profit: ₹" + netProfit);
                                System.out.println("Your business is profitable!");
                            } else if (netProfit.compareTo(BigDecimal.ZERO) < 0) {
                                System.out.println("Net Loss: ₹" + netProfit.abs());
                                System.out.println("Your expenses exceed your total income.");
                            } else {
                                System.out.println("Net Profit: ₹0.00");
                                System.out.println("Your business is at break-even.");
                            }
                            System.out.println("=============================================");
                        }
                        break;
                    case 7:
                        int year, month;
                        int currentYear = Year.now().getValue();
                        int currentMonth = LocalDate.now().getMonthValue();
                        System.out.println("You selected: View Monthly Report");
                        System.out.println("\n========== MONTHLY REPORT ==========");
                        do {
                            System.out.println("Enter Year: ");
                            while (!sc.hasNextInt()) {
                                System.out.println("Invalid year! Select correct year.");
                                sc.nextLine();
                                System.out.print("Enter Year: ");
                            }
                            year = sc.nextInt();
                            if (year < 1 || year > currentYear) {
                                System.out.println("Invalid year! Monthly reports are only available up to the current year.");
                            }
                        } while (year < 1 || year > currentYear);
                        do {
                            System.out.print("Enter Month (1-12): ");
                            while (!sc.hasNextInt()) {
                                System.out.println("Invalid input! Enter a number.");
                                sc.nextLine();
                                System.out.print("Enter Month (1-12): ");
                            }
                            month = sc.nextInt();
                            if (month < 1 || month > 12) {
                                System.out.println("Invalid month! Select between 1 and 12.");
                            }
                            if (year == currentYear && month > currentMonth) {
                                System.out.println("Future month selected! Please select the current month or a past month.");
                            }
                        } while (month < 1 || month > 12 || (year == currentYear && month > currentMonth));
                        BigDecimal monthlyRevenue=analyzer.calculateMonthlyRevenue(trans,month,year);
                        BigDecimal monthlyOtherIncome=analyzer.calculateMonthlyIncome(trans,month,year);
                        BigDecimal monthlyExpenses=analyzer.calculateMonthlyExpenses(trans,month,year);

                        BigDecimal totalIncome=monthlyRevenue.add(monthlyOtherIncome);
                        BigDecimal monthlyNetProfit=totalIncome.subtract(monthlyExpenses);
                        Map<String,BigDecimal> monthlyCategoryRevenue=analyzer.calculateMonthlyCategoryRevenue(trans,month,year);
                        Map<String,BigDecimal> monthlyCategoryIncome=analyzer.calculateMonthlyCategoryIncome(trans,month,year);
                        Map<String,BigDecimal> monthlyCategoryExpenses=analyzer.calculateMonthlyCategoryExpenses(trans,month,year);
                        System.out.println("\n========================================");
                        System.out.println("       FINSIGHT BUSINESS REPORT");
                        System.out.println("========================================");

                        System.out.println("Report Period : " + month + "/" + year);

                        System.out.println("\n----------- FINANCIAL SUMMARY -----------");
                        System.out.println("Total Revenue       : ₹" + monthlyRevenue);
                        System.out.println("Other Income        : ₹" + monthlyOtherIncome);
                        System.out.println("Total Income        : ₹" + totalIncome);
                        System.out.println("Total Expenses      : ₹" + monthlyExpenses);
                        System.out.println("----------------------------------------");

                        if (monthlyNetProfit.compareTo(BigDecimal.ZERO) > 0) {
                            System.out.println("Net Profit          : +₹" + monthlyNetProfit);
                            System.out.println("Status              : Profitable");
                        } else if (monthlyNetProfit.compareTo(BigDecimal.ZERO) < 0) {
                            System.out.println("Net Loss            : -₹" + monthlyNetProfit.abs());
                            System.out.println("Status              : Operating at a Loss");
                        } else {
                            System.out.println("Net Profit          : ₹0.00");
                            System.out.println("Status              : Break-even");
                        }
                        System.out.println("\n----------- REVENUE BREAKDOWN ------------");

                        if (monthlyCategoryRevenue.isEmpty()) {
                            System.out.println("No revenue recorded for this month.");
                        } else {
                            for (Map.Entry<String, BigDecimal> entry : monthlyCategoryRevenue.entrySet()) {
                                System.out.println(entry.getKey() + " : ₹" + entry.getValue());
                            }
                        }
                        System.out.println("\n----------- OTHER INCOME BREAKDOWN ------------");

                        if (monthlyCategoryIncome.isEmpty()) {
                            System.out.println("No other income recorded for this month.");
                        } else {
                            for (Map.Entry<String, BigDecimal> entry : monthlyCategoryIncome.entrySet()) {
                                System.out.println(entry.getKey() + " : ₹" + entry.getValue());
                            }
                        }
                        System.out.println("\n----------- EXPENSE BREAKDOWN ------------");

                        if(monthlyCategoryExpenses.isEmpty()){
                            System.out.println("No expenses recorded for this month.");
                        }
                        else{
                            for(Map.Entry<String,BigDecimal> entry: monthlyCategoryExpenses.entrySet()){
                                System.out.println(entry.getKey() + " : ₹" + entry.getValue());
                            }
                        }
                        System.out.println("========================================");
                        break;
                    case 8:
                        System.out.println("\nYou selected: View Transaction by ID");
                        System.out.print("Enter Transaction ID: ");

                        while (!sc.hasNextLong()) {
                            System.out.println("Invalid input! Please enter a valid transaction ID.");
                            sc.nextLine();
                            System.out.print("Enter Transaction ID: ");
                        }

                        long id = sc.nextLong();
                        sc.nextLine();

                        Transaction found = analyzer.findTransactionById(trans, id);

                        if (found == null) {
                            System.out.println("Transaction with ID " + id + " not found.");
                        } else {
                            System.out.println("\n========== TRANSACTION DETAILS ==========");
                            System.out.println("Transaction ID: " + found.getId());
                            System.out.println("Transaction Type: " + found.getType());
                            System.out.println("Category: " + found.getCategory());
                            System.out.println("Amount: ₹" + found.getAmount());
                            System.out.println("Description: " + found.getDescription());
                            System.out.println("Date: " + found.getTransactionDate());
                            System.out.println("Location: " + found.getLocation());
                            System.out.println("=========================================");
                        }
                        break;
                    case 9:
                        System.out.println("Thank You!!");
                        break;
                    default:
                        System.out.println("Invalid Choice!!");
                }
            }
        }

        sc.close();
    }
}
