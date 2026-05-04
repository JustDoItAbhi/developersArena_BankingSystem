package com.bankingsystem.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Transaction  implements Serializable {
    private static final long serialVersionUID = 1L;
    private String transactionId;
    private LocalDateTime timestamp;
    private double amount;
    private TransactionType type;
    private String description;
    private String relatedAccountId;
    private Transaction(TransactionBuilder builder) {
        this.transactionId = builder.transactionId;
        this.timestamp = builder.timestamp;
        this.amount = builder.amount;
        this.type = builder.type;
        this.description = builder.description;
        this.relatedAccountId = builder.relatedAccountId;
    }
    public String getTransactionId() { return transactionId; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public double getAmount() { return amount; }
    public TransactionType getType() { return type; }
    public String getDescription() { return description; }
    public String getRelatedAccountId() { return relatedAccountId; }

    @Override
    public String toString() {
        return "Transaction{" +
                "id='" + transactionId + '\'' +
                ", amount=" + amount +
                ", type=" + type +
                ", date=" + timestamp +
                '}';
    }
    public static class TransactionBuilder {
        private String transactionId;
        private LocalDateTime timestamp = LocalDateTime.now(); // default to now
        private double amount;
        private TransactionType type;
        private String description;
        private String relatedAccountId;

        public TransactionBuilder(String transactionId) {
            this.transactionId = transactionId;
        }

        public TransactionBuilder amount(double amount) {
            this.amount = amount;
            return this;
        }

        public TransactionBuilder type(TransactionType type) {
            this.type = type;
            return this;
        }

        public TransactionBuilder description(String description) {
            this.description = description;
            return this;
        }

        public TransactionBuilder timestamp(LocalDateTime timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        public TransactionBuilder relatedAccountId(String relatedAccountId) {
            this.relatedAccountId = relatedAccountId;
            return this;
        }

        public Transaction build() {
            return new Transaction(this);
        }
    }
}
