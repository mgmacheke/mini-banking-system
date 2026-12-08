package org.moss;

public class BankAccount extends AbstractAccount{
    public BankAccount(double balance) {
        super(balance);
    }

    @Override
    protected void withdraw(Transaction transaction) {
        double withdrawalAmount = transaction.getAmount();

        if (withdrawalAmount > getBalance()) {
            throw new IllegalArgumentException(
                    "Withdrawal should not be greater than Balance."
            );
        }

        deductBalance(withdrawalAmount);
    }

    public void printAccountType() {
        System.out.println("Standard bank account");
    }
}
