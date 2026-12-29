package org.moss;

public class PremiumBankingFactory implements BankingFactory{
    @Override
    public Account createAccount() {
        return new PremiumAccount("John", 1000, 5000);
    }

    @Override
    public AccountObserver createNotification() {
        return new EmailNotification();
    }
}
