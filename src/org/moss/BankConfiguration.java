package org.moss;

public class BankConfiguration {
    private static BankConfiguration instance;

    private BankConfiguration(){

    }

    public static synchronized BankConfiguration getInstance(){
        if (instance == null){
            return new BankConfiguration();
        }
        return instance;
    }
}
