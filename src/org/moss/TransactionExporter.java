package org.moss;

import java.util.List;

public class TransactionExporter {
    public void exportToCsv(List<TransactionRecord> transactions) {
        if (transactions == null) {
            throw new IllegalArgumentException("Transaction list cannot be null");
        }
        System.out.println("Type,Amount,Status");
        for (TransactionRecord transactionRecord : transactions){
            System.out.println(transactionRecord.getTransaction().getType()+ ","
                    + transactionRecord.getTransaction().getAmount() + ","
                    + transactionRecord.getStatus());
        }
    }
}
