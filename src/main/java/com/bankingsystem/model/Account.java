package com.bankingsystem.model;

import com.bankingsystem.exception.InsufficientFundsException;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public abstract class Account implements Serializable {
    private static final long serialVersionUID = 1L;
    protected String accountNumber;
    protected String accountHolderId;
    protected double balance;
    protected AccountType type;
    protected LocalDate openDate;
    protected List<Transaction> transactions;
    protected boolean isActive;

    public Account(String accountNumber, String accountHolderId, double initialBalance, AccountType type) {
        this.accountNumber = accountNumber;
        this.accountHolderId = accountHolderId;
        this.balance = initialBalance;
        this.type = type;
        this.openDate = LocalDate.now();
        this.transactions = new ArrayList<>();
        this.isActive = true;
    }

    public abstract double calculateInterest(int days);

    public void deposit(double amount, String description){
        if(amount<=0){
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        this.balance+=amount;
    }
    public void withdraw(double amount, String description) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }
        if (this.balance < amount) {
            throw new InsufficientFundsException("Insufficient funds in account " + this.accountNumber);
        }
        this.balance -= amount;
    }
    public void addTransaction(Transaction transaction) {
        this.transactions.add(transaction);
    }

    public List<Transaction> getTransactions() {

        return Collections.unmodifiableList(transactions);
    }

}
