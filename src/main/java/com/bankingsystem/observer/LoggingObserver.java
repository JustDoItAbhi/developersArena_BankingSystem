package com.bankingsystem.observer;

import com.bankingsystem.model.Transaction;

import java.util.logging.Logger;

public class LoggingObserver implements TransactionObserver {
    private static final Logger LOGGER = Logger.getLogger(LoggingObserver.class.getName());

    @Override
    public void onTransaction(Transaction transaction, String accountId) {
        if (transaction.getAmount() > 100000) {
            LOGGER.info("HIGH VALUE TRANSACTION ALERT: Account " + accountId + " - " + transaction.getType() + " of amount " + transaction.getAmount());
        } else {
            LOGGER.fine("Transaction recorded: Account " + accountId + " - " + transaction.getType() + " of amount " + transaction.getAmount());
        }
    }
}