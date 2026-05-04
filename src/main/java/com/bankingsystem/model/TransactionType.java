package com.bankingsystem.model;

import java.io.Serializable;

public enum TransactionType implements Serializable {
    DEPOSIT,
    WITHDRAWAL,
    TRANSFER_IN,
    TRANSFER_OUT,
    INTEREST_APPLIED,
    LOAN_PAYMENT,
    INVESTMENT
}
