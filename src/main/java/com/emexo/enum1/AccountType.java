package com.emexo.enum1;

public enum AccountType {
    SAVINGS ("Savings Account"), CURRENT ("Current Account");

    private String accountTYpe;

    private AccountType(String accountTYpe) {
        this.accountTYpe = accountTYpe;
    }

    public String getAccountTYpe() {
        return accountTYpe;
    }
}
