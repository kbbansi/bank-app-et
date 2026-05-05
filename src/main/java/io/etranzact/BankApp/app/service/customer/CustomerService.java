package io.etranzact.BankApp.app.service.customer;

import io.etranzact.BankApp.app.dto.customer.CreateCustomerRequestModel;
import io.etranzact.BankApp.app.dto.customer.CustomerDto;
import io.etranzact.BankApp.app.dto.customer.UpdateCustomerRequestModel;
import io.etranzact.BankApp.app.util.IdGenUtil;
import io.etranzact.BankApp.domain.entity.CustomerEntity;
import io.etranzact.BankApp.domain.repo.CustomerEntityRepo;
import io.etranzact.BankApp.exceptions.GeneralException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

import static io.etranzact.BankApp.app.util.CustomerUtil.getCustomerDto;

@Service
@Slf4j
public class CustomerService {

    @Autowired
    private CustomerEntityRepo customerEntityRepo;

    @Autowired
    private CustomerAccountService customerAccountService;

    public CustomerDto createCustomer(CreateCustomerRequestModel createCustomerRequestModel) {

        CustomerValidator.validate(createCustomerRequestModel);

        var existingCustomer = customerEntityRepo.findByPhoneNumber(createCustomerRequestModel.getPhoneNumber()).isPresent();
        if (existingCustomer) {
            throw new GeneralException("Customer with phone number " + createCustomerRequestModel.getPhoneNumber() + " already exists");
        }

        var customer = CustomerEntity.builder()
                .customerID(IdGenUtil.generateCustomerId())
                .firstName(createCustomerRequestModel.getFirstName())
                .lastName(createCustomerRequestModel.getLastName())
                .phoneNumber(createCustomerRequestModel.getPhoneNumber())
                .email(createCustomerRequestModel.getEmail())
                .address(createCustomerRequestModel.getAddress())
                .build();

        var createdCustomer = customerEntityRepo.save(customer);

        var accountDetails = customerAccountService.createCustomerAccount(createdCustomer.getCustomerID(),
                createCustomerRequestModel.getStartingBalance(),
                createCustomerRequestModel.getAccountType()
        );

        log.info("Customer account created for customer {} with account details: {}", createdCustomer.getCustomerID(), accountDetails.toString());
        return getCustomerDto(customer);

    }

    public CustomerDto getCustomer(@NotNull(message = "Customer ID is required")
                                   @Size(min = 2, message = "Customer ID must be at least 2 characters long")
                                   String customerId) {
        var customer = customerEntityRepo.findByCustomerID(customerId).orElseThrow(() -> new GeneralException("Customer not found"));
        return getCustomerDto(customer);
    }


    public void deleteCustomer(String customerId) {}
}
