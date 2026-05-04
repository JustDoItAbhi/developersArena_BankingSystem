package com.bankingsystem.stratergy;

import java.io.Serializable;
@FunctionalInterface
public interface InterestStrategy extends Serializable {
    double calculateInterest(double balance, int days);
}
