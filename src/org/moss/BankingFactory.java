package org.moss;

public interface BankingFactory {
    Account createAccount();
    AccountObserver createNotification();
}
