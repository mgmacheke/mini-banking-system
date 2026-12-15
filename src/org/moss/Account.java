package org.moss;

import java.util.List;

public interface Account {
    public double getBalance();
    public List<TransactionRecord> getTransactions();
}
