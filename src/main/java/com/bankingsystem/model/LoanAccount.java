package com.bankingsystem.model;

import com.bankingsystem.exception.InvalidAccountException;
import com.bankingsystem.stratergy.InterestStrategy;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoanAccount extends Account{
    private static final long serialVersionUID = 1L;
    private InterestStrategy interestStrategy;
    private double loanAmount;

    public LoanAccount(String accountNumber, String accountHolderId, double loanAmount, InterestStrategy interestStrategy) {
        super(accountNumber, accountHolderId, -loanAmount, AccountType.LOAN); // balance is negative initially
        this.loanAmount = loanAmount;
        this.interestStrategy = interestStrategy;
    }

    @Override
    public void withdraw(double amount, String description) {
        throw new InvalidAccountException("Cannot withdraw from a Loan account.");
    }
    @Override
    public void deposit(double amount, String description) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be positive");
        }
        this.balance += amount;
    }
    @Override
    public double calculateInterest(int days) {
        if (interestStrategy != null) {
            // strategy for calculation of outstanding negative balance
            return interestStrategy.calculateInterest(Math.abs(this.balance), days);
        }
        return 0.0;
    }

}
