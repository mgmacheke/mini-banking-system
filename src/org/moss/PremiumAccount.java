package org.moss;

public class PremiumAccount extends AbstractAccount{
    private String name;
    private int dailyLimit;

    public PremiumAccount(String name, int startingBalance, int dailyLimit) {
        super(startingBalance);
        this.name = name;
        this.dailyLimit = dailyLimit;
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

    public String getName() {
        return name;
    }

    public int getDailyLimit() {
        return dailyLimit;
    }
}
