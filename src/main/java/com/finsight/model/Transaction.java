package com.finsight.model;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Transaction {
    private long id;
    private TransactionType type;
    private String category;
    private BigDecimal amount;
    private String description;
    private LocalDate transactionDate;
    private String location;
    private static long nextId=1;

    public Transaction(TransactionType type,String category,BigDecimal amount,String description,LocalDate transactionDate,String location){
        this.id=nextId++;
        this.type=type;
        this.category=category;
        this.description=description;
        this.transactionDate=transactionDate;
        this.location=location;
        this.setAmount(amount);
    }
    public long getId(){
        return id;
    }
    public TransactionType getType(){
        return type;
    }
    public String getCategory(){
        return category;
    }
    public BigDecimal getAmount(){
        return amount;
    }
    public String getDescription(){
        return description;
    }
    public LocalDate getTransactionDate(){
        return transactionDate;
    }
    public String getLocation(){
        return location;
    }

    public void setAmount(BigDecimal val){
        if(val==null||val.compareTo(BigDecimal.ZERO)<=0){
            System.out.println("Invalid Amount!!");
            return;
        }
        this.amount=val;
    }

    public void setType(TransactionType type) {
        if (type == null) {
            throw new IllegalArgumentException("Transaction type cannot be null.");
        }
        this.type = type;
    }

    public void setCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Category cannot be empty.");
        }
        this.category = category.trim();
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setTransactionDate(LocalDate transactionDate) {
        if (transactionDate == null) {
            throw new IllegalArgumentException("Transaction date cannot be null.");
        }
        this.transactionDate = transactionDate;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
