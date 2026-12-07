package org.moss;

public class SavingsAccount implements Account{
    private double balance;

    public SavingsAccount(double balance) {
        if (balance < 0){
            throw  new IllegalArgumentException("Balance should not start on negative amount");
        }
        this.balance = balance;
    }

    @Override
    public double getBalance() {
        return balance;
    }

    @Override
    public void processTransaction(Transaction transaction) {
        if (transaction == null) {
            throw new IllegalArgumentException("Transaction must not be null");
        }
        if (TransactionType.DEPOSIT == transaction.getType()){
            balance =  balance + transaction.getAmount();
        } else if (transaction.getType() == TransactionType.WITHDRAWAL) {
            double limit = 500.00;
            double withdrawalAmount = transaction.getAmount();
            if (balance - withdrawalAmount < limit){
                throw new IllegalArgumentException("Saving account must not below 500!!!");
            }
            balance = balance - withdrawalAmount;
        }
    }
}
