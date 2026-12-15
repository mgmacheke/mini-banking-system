package org.moss;

public interface TransactableAccount extends Account {
    void processTransaction(Transaction transaction);
}
