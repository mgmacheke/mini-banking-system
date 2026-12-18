package org.moss;

public class BankAccount extends AbstractAccount{
    private WithdrawalStrategy withdrawalStrategy;

    public BankAccount(double balance, WithdrawalStrategy withdrawalStrategy) {
        super(balance);
        this.withdrawalStrategy = withdrawalStrategy;
    }

    @Override
    protected void withdraw(Transaction transaction) {
        double withdrawalAmount = transaction.getAmount();

        if (!withdrawalStrategy.canWithdraw(getBalance(), withdrawalAmount)) {
            throw new IllegalArgumentException("Withdrawal not allowed");
        }

        deductBalance(withdrawalAmount);
    }

    public void printAccountType() {
        System.out.println("Standard bank account");
    }
}
