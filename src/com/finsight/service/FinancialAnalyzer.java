package com.finsight.service;
import com.finsight.model.Transaction;
import com.finsight.model.TransactionType;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FinancialAnalyzer {

    public BigDecimal calculateTotalIncome(List<Transaction> Transaction){
        BigDecimal totalIncome=BigDecimal.ZERO;
        for(Transaction t:Transaction){
            if(t.getType()== TransactionType.INCOME){
                totalIncome=totalIncome.add(t.getAmount());
            }
        }
        return totalIncome;
    }

    public BigDecimal calculateTotalExpenses(List<Transaction>Transaction){
        BigDecimal totalExpenses=BigDecimal.ZERO;
        for(Transaction t:Transaction){
            if(t.getType()==TransactionType.EXPENSE){
                totalExpenses=totalExpenses.add(t.getAmount());
            }
        }
        return totalExpenses;
    }

    public Map<String,BigDecimal> calculateCategoryExpenses(List<Transaction>Transaction){
        HashMap<String,BigDecimal> categoryExpense=new HashMap<>();
        for(Transaction t:Transaction){
            if(t.getType()==TransactionType.EXPENSE){
                BigDecimal current=categoryExpense.getOrDefault(
                        t.getCategory(),BigDecimal.ZERO
                );
                BigDecimal updated=current.add(t.getAmount());
                categoryExpense.put(t.getCategory(),updated);
            }
        }
        return categoryExpense;
    }
}
