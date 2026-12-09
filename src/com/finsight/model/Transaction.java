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
}
