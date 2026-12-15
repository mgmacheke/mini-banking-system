package org.moss;

public class TransferService {
    public void transfer(TransactableAccount source, TransactableAccount destination, double amount){

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        if (source == destination){
            throw new IllegalArgumentException("Cannot transfer to the same account");
        }

        source.processTransaction(new Transaction(TransactionType.WITHDRAWAL, amount));
        try {
            destination.processTransaction(new Transaction(TransactionType.DEPOSIT, amount));
        } catch (IllegalArgumentException e) {
            source.processTransaction(new Transaction(TransactionType.DEPOSIT, amount));
            throw e;
        }
    }
}
