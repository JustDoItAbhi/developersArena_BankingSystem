package com.bankingsystem.stratergy;

public class FixedDepositInterestStrategy implements InterestStrategy{
    private static final long serialVersionUID = 1L;
    private static final double RATE = 0.065; // 6.5% p.a.
    @Override
    public double calculateInterest(double balance, int days) {
        return balance * RATE * days / 365.0;
    }
}
