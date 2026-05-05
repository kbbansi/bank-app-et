package io.etranzact.BankApp.app.util;

import io.etranzact.BankApp.app.dto.transactionhistory.TransactionHistoryDto;
import io.etranzact.BankApp.domain.entity.TransactionHistory;
import io.etranzact.BankApp.domain.enums.TransactionType;

public class TransactionHistoryUtil {

    public static TransactionHistoryDto getTransactionHistoryDto(TransactionHistory transactionHistory) {
        return TransactionHistoryDto.builder()
                .transactionID(transactionHistory.getTransactionId())
                .accountNumber(transactionHistory.getAccount().getAccountNumber())
                .customerId(transactionHistory.getCustomer().getCustomerID())
                .amount(transactionHistory.getTransactionAmount())
                .transactionType(transactionHistory.getTransactionType().toString())
                .transactionDate(transactionHistory.getTransactionDate())
                .build();
    }
}
