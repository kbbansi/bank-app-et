package io.etranzact.BankApp.app.util;

import io.etranzact.BankApp.app.dto.customeraccount.CreateCustomerAccountRequestModel;
import io.etranzact.BankApp.app.dto.customeraccount.CustomerAccountDto;
import io.etranzact.BankApp.domain.entity.CustomerAccount;

public class CustomerAccountUtil {

    public static CustomerAccountDto getCustomerAccountDto(CustomerAccount customerAccount) {
        return CustomerAccountDto.builder()
                .customerId(customerAccount.getCustomer().getCustomerID())
                .accountNumber(customerAccount.getAccountNumber())
                .accountType(customerAccount.getAccountType().name())
                .currentBalance(customerAccount.getCurrentBalance())
                .availableBalance(customerAccount.getAvailableBalance())
                .build();
    }
}
