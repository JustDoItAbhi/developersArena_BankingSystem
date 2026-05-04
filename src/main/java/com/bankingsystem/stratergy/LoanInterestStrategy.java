package com.bankingsystem.stratergy;

public class LoanInterestStrategy implements  InterestStrategy {
    private static final long serialVersionUID = 1L;
    private static final double RATE = 0.12; // 12.0% p.a.

    @Override
    public double calculateInterest(double balance, int days) {
        // Loan balance calculated on the absolute value
        return balance * RATE * days / 365.0;
    }
}
