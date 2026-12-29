package org.moss;

public class PremiumAccountBuilder {
    private String name;
    private int startingBalance;
    private int dailyLimit;

    public PremiumAccountBuilder name(String name) {
        this.name = name;
        return this;
    }

    public PremiumAccountBuilder startingBalance(int startingBalance){
        this.startingBalance = startingBalance;
        return this;
    }

    public PremiumAccountBuilder dailyLimit(int dailyLimit){
        this.dailyLimit = dailyLimit;
        return this;
    }

    public PremiumAccount build() {
        return new PremiumAccount(name, startingBalance, dailyLimit);
    }

}
