package org.moss;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

public class BankAccount extends AbstractAccount{
    private WithdrawalStrategy withdrawalStrategy;
    private List<AccountObserver> observers = new ArrayList<>();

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

    public void setWithdrawalStrategy(WithdrawalStrategy withdrawalStrategy) {
        if (withdrawalStrategy == null){
            throw new IllegalArgumentException("withdrawalStrategy should not be null!");
        }
        this.withdrawalStrategy = withdrawalStrategy;
    }

    private void addObserver(AccountObserver accountObserver){
        observers.add(accountObserver);
    }

    private void removeObserver(AccountObserver accountObserver){
        observers.remove(accountObserver);
    }

    private void notifyObservers(Transaction transaction){
        for (AccountObserver accountObserver : observers){
            accountObserver.update(transaction);
        }
    }
}
