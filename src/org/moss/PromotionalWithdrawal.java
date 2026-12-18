package org.moss;

public class PromotionalWithdrawal implements WithdrawalStrategy{
    @Override
    public boolean canWithdraw(double balance, double amount) {
        return balance - amount >= -1000;
    }
}
