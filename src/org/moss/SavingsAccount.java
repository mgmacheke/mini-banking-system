package org.moss;

public class SavingsAccount extends AbstractAccount{

    public SavingsAccount(double balance) {
        super(balance);
    }

    @Override
    protected void withdraw(Transaction transaction) {
        double limit = 500.00;
        double withdrawalAmount = transaction.getAmount();
        if (getBalance() - withdrawalAmount < limit){
            throw new IllegalArgumentException("Saving account must not below 500!!!");
        }
        deductBalance(withdrawalAmount);
    }
}
