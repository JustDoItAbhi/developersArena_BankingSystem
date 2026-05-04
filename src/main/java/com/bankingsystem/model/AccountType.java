package com.bankingsystem.model;

import java.io.Serializable;

public enum AccountType implements Serializable {
    SAVINGS,
    CURRENT,
    FIXED_DEPOSIT,
    LOAN
}
