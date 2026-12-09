package com.example.Task9.Entity;

import jakarta.persistence.*;

@Entity
public class Account {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int accountId;
    private String accountHolderName;
    @Column(unique=true)
    private String accountNumber;
    private String accountType;
    private String branch;
    private double balance;
    private String email;

    public int getAccountId() {
        return accountId;
    }
    public void setAccountId(int accountId) {
        this.accountId=accountId;
    }
    public String getAccountHolderName() {
        return accountHolderName;
    }
    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName=accountHolderName;
    }
    public String getAccountNumber() {
        return accountNumber;
    }
    public void setAccountNumber(String accountNumber) {
        this.accountNumber=accountNumber;
    }
    public String getAccountType() {
        return accountType;
    }
    public void setAccountType(String accountType) {
        this.accountType=accountType;
    }
    public String getBranch() {
        return branch;
    }
    public void setBranch(String branch) {
        this.branch=branch;
    }
    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        this.balance=balance;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email=email;
    }
}