package org.moss;

public class StandardBankingFactory implements BankingFactory{
    @Override
    public Account createAccount() {
        return new BankAccount(1000, new NormalWithdrawal());
    }

    @Override
    public AccountObserver createNotification() {
        return new SmsNotification();
    }
}
