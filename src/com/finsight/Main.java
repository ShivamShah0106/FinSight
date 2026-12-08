package com.finsight;
import com.finsight.model.Transaction;
import com.finsight.model.TransactionType;
import com.finsight.service.FinancialAnalyzer;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to FinSight");
        System.out.println("Your financial intelligence journey starts here");
        Transaction tr=new Transaction(1,TransactionType.EXPENSE,"Food",new BigDecimal("500"),"Lunch",LocalDate.now(),"Ahmedabad");
        Transaction tr1=new Transaction(2,TransactionType.EXPENSE,"Travel",new BigDecimal("200"),"For Wedding",LocalDate.now(),"Ahmedabad to Surat");
        Transaction tr2=new Transaction(3,TransactionType.EXPENSE,"Food",new BigDecimal("700"),"Dinner",LocalDate.now(),"Surat");
        Transaction tr3=new Transaction(4,TransactionType.INCOME,"Salary",new BigDecimal("40000"),"Monthly Salary",LocalDate.now(),"Ahmedabad");

        ArrayList<Transaction>transactions=new ArrayList<>();

        transactions.add(tr);
        transactions.add(tr1);
        transactions.add(tr2);
        transactions.add(tr3);

        FinancialAnalyzer analyzer=new FinancialAnalyzer();
        BigDecimal totalIncome=analyzer.calculateTotalIncome(transactions);
        BigDecimal totalExpenses=analyzer.calculateTotalExpenses(transactions);
        Map<String,BigDecimal> categoryExpenses=analyzer.calculateCategoryExpenses(transactions);
        System.out.println("\nCategory-wise Expense:");
        for(String category:categoryExpenses.keySet()){
            System.out.println(category + ": Rs. " + categoryExpenses.get(category));
        }
        System.out.println("-----------------------------------------------");
        System.out.println("Total Income:Rs. " + totalIncome);
        System.out.println("Total Expenses:Rs. " + totalExpenses);
        System.out.println("Total Transactions: " + transactions.size());


    }
}
