package com.bankingsystem.model;

import com.bankingsystem.stratergy.InterestStrategy;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SavingsAccount extends Account{
    private static final long serialVersionUID = 1L;
    private InterestStrategy interestStrategy;
    public SavingsAccount(String accountNumber, String accountHolderId, double initialBalance, InterestStrategy interestStrategy) {
        super(accountNumber, accountHolderId, initialBalance, AccountType.SAVINGS);
        this.interestStrategy = interestStrategy;
    }
    @Override
    public double calculateInterest(int days) {
        if (interestStrategy != null) {
            return interestStrategy.calculateInterest(this.balance, days);
        }
        return 0.0;
    }

}
