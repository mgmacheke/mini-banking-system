package org.moss;

public class BankAccount implements Account{
    private double balance;

    public BankAccount(double balance) {
        if (balance < 0){
            throw  new IllegalArgumentException("Balance should not start on negative amount");
        }
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void processTransaction(Transaction transaction) {
        if (transaction == null) {
            throw new IllegalArgumentException("Transaction must not be null");
        }
        if (TransactionType.DEPOSIT == transaction.getType()){
            balance = balance + transaction.getAmount();
        } else if (transaction.getType() == TransactionType.WITHDRAWAL) {
            int withdrawalAmount = transaction.getAmount();
            balance = balance - withdrawalAmount;
        }
    }

    public void printAccountType() {
        System.out.println("Standard bank account");
    }
}
