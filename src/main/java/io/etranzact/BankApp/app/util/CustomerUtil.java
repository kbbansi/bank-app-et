package io.etranzact.BankApp.app.util;

import io.etranzact.BankApp.app.dto.customer.CustomerDto;
import io.etranzact.BankApp.domain.entity.CustomerEntity;

public class CustomerUtil {

    public static CustomerDto getCustomerDto(CustomerEntity customerEntity) {
        return CustomerDto.builder()
                .id(customerEntity.getId())
                .customerId(customerEntity.getCustomerID())
                .email(customerEntity.getEmail())
                .phoneNumber(customerEntity.getPhoneNumber())
                .address(customerEntity.getAddress())
                .title(customerEntity.getTitle())
                .firstName(customerEntity.getFirstName())
                .lastName(customerEntity.getLastName())
                .otherNames(customerEntity.getOtherNames())
                .build();
    }

}
