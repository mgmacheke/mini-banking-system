package org.moss;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class AbstractAccount implements TransactableAccount {
    private double balance;
    private List<TransactionRecord> transactions = new ArrayList<>();

    public AbstractAccount(double startingBalance) {
        if (startingBalance < 0) {
            throw new IllegalArgumentException(
                    "Balance should not start on negative amount"
            );
        }
        this.balance = startingBalance;
    }

    @Override
    public double getBalance() {
        return balance;
    }

    protected void validateTransaction(Transaction transaction) {
        if (transaction == null) {
            throw new IllegalArgumentException("Transaction must not be null");
        }
    }

    protected void deposit(Transaction transaction) {
        balance = balance + transaction.getAmount();
    }

    protected abstract void withdraw(Transaction transaction);

    @Override
    public void processTransaction(Transaction transaction) {
        validateTransaction(transaction);

        try {
            if (transaction.getType() == TransactionType.DEPOSIT) {
                deposit(transaction);
            } else if (transaction.getType() == TransactionType.WITHDRAWAL) {
                withdraw(transaction);
            }
            transactions.add(new TransactionRecord(transaction, TransactionStatus.SUCCESSFUL));
        }catch (IllegalArgumentException e){
            transactions.add(new TransactionRecord(transaction, TransactionStatus.FAILED));
            throw e;
        }

    }

    protected void deductBalance(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        balance = balance - amount;
    }

    public List<TransactionRecord> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }
}
