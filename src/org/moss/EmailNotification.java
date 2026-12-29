package org.moss;

public class EmailNotification implements AccountObserver{
    @Override
    public void update(Transaction transaction) {
        System.out.println( "An Email has been sent "+ transaction.getType());
    }
}
