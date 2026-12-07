package org.moss;

public interface Account {
    public double getBalance();
    public void processTransaction(Transaction transaction);
}
