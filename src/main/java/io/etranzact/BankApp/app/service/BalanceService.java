package io.etranzact.BankApp.app.service;

import io.etranzact.BankApp.app.dto.customeraccount.BalanceDto;
import io.etranzact.BankApp.domain.repo.CustomerAccountRepo;
import io.etranzact.BankApp.domain.repo.CustomerEntityRepo;
import io.etranzact.BankApp.exceptions.GeneralException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BalanceService {

    @Autowired
    CustomerAccountRepo customerAccountRepo;

    @Autowired
    CustomerEntityRepo customerEntityRepo;

    public BalanceDto getBalance(String customerId, String accountNumber) {
        // verify customer
        var customerEntity = customerEntityRepo.findByCustomerID(customerId).orElseThrow(() -> new GeneralException("Customer not found"));

        // verify customer account
        var accountEntity = customerAccountRepo.findByAccountNumber(accountNumber).orElseThrow(() -> new GeneralException("Account not found"));

        // return balance

        return BalanceDto.builder()
                .customerId(customerEntity.getCustomerID())
                .accountNumber(accountEntity.getAccountNumber())
                .currentBalance(accountEntity.getCurrentBalance())
                .availableBalance(accountEntity.getAvailableBalance())
                .build();
    }
}
