package io.etranzact.BankApp.domain.enums;

import lombok.Getter;

@Getter
public enum TransactionType {
    CREDIT("CREDIT"),
    DEBIT("DEBIT"),
    REVERSAL("REVERSAL");

    private final String transactionType;

    TransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public TransactionType fromString(String transactionType) {
        return TransactionType.valueOf(transactionType);
    }
}
