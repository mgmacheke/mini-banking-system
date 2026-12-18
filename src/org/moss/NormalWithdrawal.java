package org.moss;

public class NormalWithdrawal implements WithdrawalStrategy{
    @Override
    public boolean canWithdraw(double balance, double amount) {
        return balance >= amount;
    }
}
