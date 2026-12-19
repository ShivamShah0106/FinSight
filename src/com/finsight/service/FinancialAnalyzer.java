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

    public BigDecimal calculateMonthlyExpenses(List<Transaction>transactions,int month,int year){
        BigDecimal total=BigDecimal.ZERO;
        for(Transaction t:transactions){
            if(t.getType()==TransactionType.EXPENSE && t.getTransactionDate().getMonthValue()==month && t.getTransactionDate().getYear()==year){
                total=total.add(t.getAmount());
            }
        }
        return total;
    }

    public Map<String,BigDecimal> calculateMonthlyCategoryExpenses(List<Transaction>transactions,int month,int year){
        HashMap<String,BigDecimal> categoryExpense=new HashMap<>();
        for(Transaction t:transactions){
            if(t.getType()==TransactionType.EXPENSE && t.getTransactionDate().getMonthValue()==month && t.getTransactionDate().getYear()==year){
                BigDecimal current=categoryExpense.getOrDefault(
                        t.getCategory(),BigDecimal.ZERO
                );
                BigDecimal updated=current.add(t.getAmount());
                categoryExpense.put(t.getCategory(),updated);
            }
        }
        return categoryExpense;
    }

    public BigDecimal calculateMonthlyIncome(List<Transaction>transactions,int month,int year){
        BigDecimal total=BigDecimal.ZERO;
        for(Transaction t:transactions){
            if(t.getType()==TransactionType.INCOME && t.getTransactionDate().getMonthValue()==month && t.getTransactionDate().getYear()==year){
                total=total.add(t.getAmount());
            }
        }
        return total;
    }

    public Map<String,BigDecimal> calculateMonthlyCategoryIncome(List<Transaction>transactions,int month,int year){
        HashMap<String,BigDecimal> categoryIncome=new HashMap<>();
        for(Transaction t:transactions){
            if(t.getType()==TransactionType.INCOME && t.getTransactionDate().getMonthValue()==month && t.getTransactionDate().getYear()==year){
                BigDecimal current=categoryIncome.getOrDefault(
                        t.getCategory(),BigDecimal.ZERO
                );
                BigDecimal updated=current.add(t.getAmount());
                categoryIncome.put(t.getCategory(),updated);
            }
        }
        return categoryIncome;
    }

    //Business Logic  / totalExpense is same as normal one

    public BigDecimal calculateTotalRevenue(List<Transaction>transactions){
        BigDecimal totalRevenue=BigDecimal.ZERO;
        for(Transaction t:transactions){
            if(t.getType()==TransactionType.REVENUE){
                totalRevenue=totalRevenue.add(t.getAmount());
            }
        }
        return totalRevenue;
    }

    public BigDecimal calculateNetProfit(List<Transaction>transactions){
        BigDecimal totalRevenue=calculateTotalRevenue(transactions);
        BigDecimal totalExpenses=calculateTotalExpenses(transactions);
        BigDecimal totalOtherIncome=calculateTotalIncome(transactions);
        BigDecimal total=totalRevenue.add(totalOtherIncome);

        return total.subtract(totalExpenses);
    }

    public Map<String,BigDecimal> calculateCategoryRevenue(List<Transaction>transactions){
        HashMap<String,BigDecimal> categoryRevenue=new HashMap<>();
        for(Transaction t:transactions){
            if(t.getType()==TransactionType.REVENUE){
                BigDecimal current=categoryRevenue.getOrDefault(
                        t.getCategory(),BigDecimal.ZERO
                );
                BigDecimal updated=current.add(t.getAmount());
                categoryRevenue.put(t.getCategory(),updated);
            }
        }
        return categoryRevenue;
    }

    public BigDecimal calculateMonthlyRevenue(List<Transaction>transactions,int month,int year){
        BigDecimal totalRevenue=BigDecimal.ZERO;
        for(Transaction t:transactions){
            if(t.getType()==TransactionType.REVENUE && t.getTransactionDate().getMonthValue()==month && t.getTransactionDate().getYear()==year){
                totalRevenue=totalRevenue.add(t.getAmount());
            }
        }
        return totalRevenue;
    }

    public Map<String,BigDecimal> calculateMonthlyCategoryRevenue(List<Transaction>transactions,int month,int year){
        HashMap<String,BigDecimal> monthlyRevenue=new HashMap<>();
        for(Transaction t:transactions){
            if(t.getType()==TransactionType.REVENUE && t.getTransactionDate().getMonthValue()==month && t.getTransactionDate().getYear()==year){
                BigDecimal current=monthlyRevenue.getOrDefault(
                        t.getCategory(),BigDecimal.ZERO
                );
                BigDecimal updated=current.add(t.getAmount());
                monthlyRevenue.put(t.getCategory(),updated);
            }
        }
        return monthlyRevenue;
    }

    public BigDecimal calculateMonthlyNetProfit(List<Transaction>transactions,int month,int year){
        BigDecimal monthlyRevenue=calculateMonthlyRevenue(transactions,month,year);
        BigDecimal monthlyExpenses=calculateMonthlyExpenses(transactions,month,year);

        return monthlyRevenue.subtract(monthlyExpenses);
    }

    public Transaction findTransactionById(List<Transaction>transactions,long id){
        Transaction target = null;
        for(Transaction t:transactions){
            if(t.getId()==id){
                target=t;
                break;
            }
        }
        return target;
    }

}
