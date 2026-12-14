package org.moss;

public class TransactionRecord {
    private final Transaction transaction;
    private final TransactionStatus status;

    public TransactionRecord(Transaction transaction, TransactionStatus status) {
        if (transaction == null){
            throw new IllegalArgumentException("transaction must not be null.");
        }
        if (status == null){
            throw new IllegalArgumentException("status must not be null.");
        }
        this.transaction = transaction;
        this.status = status;
    }

    public Transaction getTransaction() {
        return transaction;
    }

    public TransactionStatus getStatus() {
        return status;
    }
}
