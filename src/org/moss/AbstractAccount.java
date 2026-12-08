package org.moss;

public abstract class AbstractAccount implements Account {
    private double balance;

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

        if (transaction.getType() == TransactionType.DEPOSIT) {
            deposit(transaction);
        } else if (transaction.getType() == TransactionType.WITHDRAWAL) {
            withdraw(transaction);
        }
    }

    protected void deductBalance(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        balance = balance - amount;
    }
}
