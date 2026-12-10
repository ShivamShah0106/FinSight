package com.finsight;
import java.util.Scanner;
import com.finsight.model.Transaction;
import com.finsight.model.TransactionType;
import com.finsight.service.FinancialAnalyzer;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Welcome to FinSight");
        System.out.println("Your financial intelligence journey starts here");
        int choice=0;
        ArrayList<Transaction> trans=new ArrayList<>();
        FinancialAnalyzer analyzer=new FinancialAnalyzer();
        while(choice!=6){
            System.out.println("\n");
            System.out.println("========================");
            System.out.println("        FINSIGHT        ");
            System.out.println("========================");
            System.out.println("1. Add Transactions");
            System.out.println("2. View All Transactions");
            System.out.println("3. View Total Income");
            System.out.println("4. View Total Expenses");
            System.out.println("5. View Monthly Report");
            System.out.println("6. Exit");
            System.out.println("\n");
            System.out.print("Enter your choice: ");
            while (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number between 1 and 6.");
                sc.nextLine();
                System.out.print("Enter choice: ");
            }
            choice=sc.nextInt();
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
                    while (!sc.hasNextInt()) {
                        System.out.println("Invalid input! Please enter 1 or 2.");
                        sc.nextLine();
                        System.out.print("Enter choice: ");
                    }
                    typeChoice=sc.nextInt();
                    sc.nextLine();
                    if(typeChoice==1){
                        type=TransactionType.INCOME;
                    }
                    else if(typeChoice==2){
                        type=TransactionType.EXPENSE;
                    }
                    else{
                        System.out.println("Invalid Choice!!");
                        continue;
                    }
                    String category,description,location;
                    BigDecimal amount;
                    do {
                        System.out.print("Enter Category: ");
                        category = sc.nextLine().trim();
                        if (category.isEmpty()){
                            System.out.println("Category cannot be empty. Try again!");
                        }
                    }while(category.isEmpty()) ;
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
                    description=sc.nextLine();
                    System.out.print("Enter transaction date (YYYY-MM-DD): ");
                    LocalDate date=LocalDate.parse(sc.nextLine());
                    System.out.print("Enter Location: ");
                    location=sc.nextLine();

                    Transaction transaction=new Transaction(type,category,amount,description,date,location);
                    trans.add(transaction);
                    System.out.println("Transaction Added Successfully!");
                    System.out.println("Transaction ID: " + transaction.getId());
                    break;

                case 2:
                    System.out.println("\nYou selected: View All Transactions");
                    if(trans.isEmpty()){
                        System.out.println("No Transactions Yet!!");
                        System.out.println("You haven't added any transactions.");
                        System.out.println("Start by adding your first transaction to see your financial activity here.");
                    }
                    else{
                        System.out.println("\n========== ALL TRANSACTIONS ==========");
                        for(Transaction t:trans){
                            System.out.println("\n------------------------------------------");
                            System.out.println("Transaction ID: " + t.getId());
                            System.out.println("Transaction Type: " +t.getType());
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
                    System.out.println("You selected: View Monthly Report");
                    break;

                case 6:
                    System.out.println("Thank You!!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        }
        sc.close();
    }
}
