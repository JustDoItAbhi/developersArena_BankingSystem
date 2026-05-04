package com.bankingsystem.factory;

import com.bankingsystem.model.Transaction;
import com.bankingsystem.model.TransactionType;

import java.util.UUID;

public class TransactionFactory {
    public static Transaction createTransaction(TransactionType type, double amount, String description, String relatedAccountId) {
        return new Transaction.TransactionBuilder(UUID.randomUUID().toString())
                .type(type)
                .amount(amount)
                .description(description)
                .relatedAccountId(relatedAccountId)
                .build();
    }
}
