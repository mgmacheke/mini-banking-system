package org.moss;

public class Transaction {
    private final TransactionType type;
    private final double amount;

    public Transaction(TransactionType type, double amount){
        if (type == null) {
            throw new IllegalArgumentException(
                    "Transaction Type must not be null"
            );
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        this.type = type;
        this.amount = amount;
    }


    public TransactionType getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }
}
