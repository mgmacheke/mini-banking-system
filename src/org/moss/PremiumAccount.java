package org.moss;

public class PremiumAccount extends AbstractAccount{
    public PremiumAccount(double startingBalance) {
        super(startingBalance);
    }

    @Override
    protected void withdraw(Transaction transaction) {
        double limit = -2000.00;
        double withdrawalAmount = transaction.getAmount();
        if (getBalance() - withdrawalAmount < limit){
            throw new IllegalArgumentException("Premium account has a 2000 only!!!");
        }
        deductBalance(withdrawalAmount);
    }
}
