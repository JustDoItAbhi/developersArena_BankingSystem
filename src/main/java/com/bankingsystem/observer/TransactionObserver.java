package com.bankingsystem.observer;

import com.bankingsystem.model.Transaction;

@FunctionalInterface
public interface TransactionObserver {
    void onTransaction(Transaction transaction, String accountId);
}
