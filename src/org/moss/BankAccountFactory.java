package org.moss;

public class BankAccountFactory implements AccountFactory{
    @Override
    public Account createAccount() {
        return new BankAccount(1000, new NormalWithdrawal());
    }
}
