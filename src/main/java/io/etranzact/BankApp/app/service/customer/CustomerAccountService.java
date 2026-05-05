package io.etranzact.BankApp.app.service.customer;

import io.etranzact.BankApp.app.dto.customeraccount.CreateCustomerAccountRequestModel;
import io.etranzact.BankApp.app.dto.customeraccount.CustomerAccountDto;
import io.etranzact.BankApp.app.dto.customeraccount.UpdateCustomerAccountRequestModel;
import io.etranzact.BankApp.app.util.CustomerAccountUtil;
import io.etranzact.BankApp.app.util.CustomerUtil;
import io.etranzact.BankApp.app.util.IdGenUtil;
import io.etranzact.BankApp.domain.entity.CustomerAccount;
import io.etranzact.BankApp.domain.enums.AccountType;
import io.etranzact.BankApp.domain.repo.CustomerAccountRepo;
import io.etranzact.BankApp.domain.repo.CustomerEntityRepo;
import io.etranzact.BankApp.exceptions.GeneralException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

import static io.etranzact.BankApp.app.util.CustomerAccountUtil.getCustomerAccountDto;

@Service
public class CustomerAccountService {



    @Autowired
    private CustomerAccountRepo customerAccountRepo;

    @Autowired
    private CustomerEntityRepo customerEntityRepo;

    public CustomerAccountDto createCustomerAccount(String customerId, BigDecimal initialDeposit, String accountType) {


        // validate initial deposit
        if (initialDeposit == null || initialDeposit.compareTo(BigDecimal.ZERO) <= 0) {
            throw new GeneralException("Initial deposit must be greater than zero");
        }

        // generate account id
        var accountId = IdGenUtil.generateAccountId();

        var customerEntity = customerEntityRepo.findByCustomerID(customerId).orElseThrow(() -> new GeneralException("Customer not found"));

        var type = AccountType.valueOf(accountType);

        var customerAccount = CustomerAccount.builder()
                .customer(customerEntity)
                .accountNumber(accountId)
                .availableBalance(initialDeposit)
                .currentBalance(initialDeposit)
                .accountType(type)
                .build();

        customerAccountRepo.save(customerAccount);

        return getCustomerAccountDto(customerAccount);
    }

    public CustomerAccountDto getCustomerAccount(Long customerId) {

//        var customer = customerService.getCustomer(customerId);

        var customerAccount = customerAccountRepo.findByCustomerId(customerId).orElseThrow(() -> new GeneralException("Customer account not found"));

        return getCustomerAccountDto(customerAccount);
    }

}
