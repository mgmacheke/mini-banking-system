package org.moss;

public class BankAccount {
    private double startingBalance;

    public BankAccount(double startingBalance) {
        if (startingBalance < 0){
            throw  new IllegalArgumentException("Balance should not start on negative amount");
        }
        this.startingBalance = startingBalance;
    }

    public double getStartingBalance() {
        return startingBalance;
    }
}
