package com.bankingsystem.model;

import com.bankingsystem.exception.InvalidAccountException;
import com.bankingsystem.stratergy.InterestStrategy;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FixedDepositAccount extends Account {
    private static final long serialVersionUID = 1L;
    private InterestStrategy interestStrategy;
    private int maturityPeriodMonths;
    public FixedDepositAccount(String accountNumber, String accountHolderId, double initialBalance, InterestStrategy interestStrategy, int maturityPeriodMonths) {
        super(accountNumber, accountHolderId, initialBalance, AccountType.FIXED_DEPOSIT);
        this.interestStrategy = interestStrategy;
        this.maturityPeriodMonths = maturityPeriodMonths;
    }
    @Override
    public void withdraw(double amount, String description) {
        LocalDate maturityDate = this.openDate.plusMonths(maturityPeriodMonths);
        if (LocalDate.now().isBefore(maturityDate)) {
            throw new InvalidAccountException("Cannot withdraw before maturity date: " + maturityDate);
        }
        super.withdraw(amount, description);
    }
    @Override
    public double calculateInterest(int days) {
        if (interestStrategy != null) {
            return interestStrategy.calculateInterest(this.balance, days);
        }
        return 0.0;
    }
}
