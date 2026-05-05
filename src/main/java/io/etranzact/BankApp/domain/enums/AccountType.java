package io.etranzact.BankApp.domain.enums;

import lombok.Getter;

@Getter
public enum AccountType {
    SAVINGS("SAVINGS"),
    CHECKING("CHECKING"),
    CREDIT("CREDIT");

    private final String accountType;

    AccountType(String accountType) {
        this.accountType = accountType;
    }


    public AccountType fromString(String accountType) {
        return AccountType.valueOf(accountType);
    }
}