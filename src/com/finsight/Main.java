package com.finsight;
import com.finsight.model.Transaction;
import com.finsight.model.TransactionType;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to FinSight");
        System.out.println("Your financial intelligence journey starts here");
        Transaction tr=new Transaction(1,TransactionType.EXPENSE,"Food",new BigDecimal("500"),"Lunch",LocalDate.now(),"Ahmedabad");
        Transaction tr1=new Transaction(2,TransactionType.EXPENSE,"Travel",new BigDecimal("200"),"For Wedding",LocalDate.now(),"Ahmedabad to Surat");
        Transaction tr2=new Transaction(3,TransactionType.EXPENSE,"Food",new BigDecimal("700"),"Dinner",LocalDate.now(),"Surat");
        Transaction tr3=new Transaction(4,TransactionType.INCOME,"Salary",new BigDecimal("40000"),"Monthly Salary",LocalDate.now(),"Ahmedabad");

        ArrayList<Transaction>transactions=new ArrayList<>();
        HashMap<String,BigDecimal> categoryExpenses=new HashMap<>();

        transactions.add(tr);
        transactions.add(tr1);
        transactions.add(tr2);
        transactions.add(tr3);
        BigDecimal totalExpenses=new BigDecimal("0");
        BigDecimal totalIncome=new BigDecimal("0");
        for(Transaction t:transactions){
            System.out.println("-----------------------------------------------");
            System.out.println("Transaction ID: " + t.getId());
            System.out.println("Category: " + t.getCategory());
            System.out.println("Transaction Amount: " + t.getAmount());
            System.out.println("Transaction Date: " + t.getTransactionDate());
            if(t.getType()==TransactionType.EXPENSE) {
                totalExpenses = totalExpenses.add(t.getAmount());
                BigDecimal current=categoryExpenses.getOrDefault(
                        t.getCategory(),BigDecimal.ZERO
                );
                BigDecimal updated=current.add(t.getAmount());
                categoryExpenses.put(t.getCategory(), updated);
            }
            else if(t.getType()==TransactionType.INCOME){
                totalIncome=totalIncome.add(t.getAmount());
            }
        }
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
