package org.moss;

public class SmsNotification implements AccountObserver{
    @Override
    public void update(Transaction transaction) {
        System.out.println( "An Sms has been sent "+ transaction.getType());
    }
}
