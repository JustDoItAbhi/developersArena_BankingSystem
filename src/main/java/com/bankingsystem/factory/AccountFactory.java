package com.bankingsystem.factory;

import com.bankingsystem.model.*;
import com.bankingsystem.stratergy.CurrentInterestStrategy;
import com.bankingsystem.stratergy.FixedDepositInterestStrategy;
import com.bankingsystem.stratergy.LoanInterestStrategy;
import com.bankingsystem.stratergy.SavingsInterestStrategy;

public class AccountFactory {
    public static Account createAccount(String accountTypeStr, String accountNumber, String customerId, double initialBalance, Object... additionalParams) {
        AccountType type = AccountType.valueOf(accountTypeStr.toUpperCase());
        switch (type) {
            case SAVINGS:
                return new SavingsAccount(accountNumber, customerId, initialBalance, new SavingsInterestStrategy());
            case CURRENT:
                double overdraftLimit = (additionalParams.length > 0) ? (Double) additionalParams[0] : 10000.0;
                return new CurrentAccount(accountNumber, customerId, initialBalance, new CurrentInterestStrategy(), overdraftLimit);
            case FIXED_DEPOSIT:
                int period = (additionalParams.length > 0) ? (Integer) additionalParams[0] : 12; // 12 months default
                return new FixedDepositAccount(accountNumber, customerId, initialBalance, new FixedDepositInterestStrategy(), period);
            case LOAN:
                return new LoanAccount(accountNumber, customerId, initialBalance, new LoanInterestStrategy());
            default:
                throw new IllegalArgumentException("Unknown account type: " + type);
        }

    }
}
