package com.bankingsystem.model;

import com.bankingsystem.exception.InsufficientFundsException;
import com.bankingsystem.stratergy.InterestStrategy;
import lombok.Data;

@Data
public class CurrentAccount extends Account{
    private static final long serialVersionUID = 1L;
    private InterestStrategy interestStrategy;
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, String accountHolderId, double initialBalance,
                          InterestStrategy interestStrategy, double overdraftLimit) {
        super(accountNumber, accountHolderId, initialBalance, AccountType.CURRENT);
        this.interestStrategy = interestStrategy;
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public double calculateInterest(int days) {
        if (interestStrategy != null && this.balance > 0) {
            return interestStrategy.calculateInterest(this.balance, days);
        }
        return 0.0;
    }

    @Override
    public void withdraw(double amount, String description) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }
        if (this.balance + overdraftLimit < amount) {
            throw new InsufficientFundsException("Overdraft limit exceeded for account " + this.accountNumber);
        }
        this.balance -= amount;
    }
}
