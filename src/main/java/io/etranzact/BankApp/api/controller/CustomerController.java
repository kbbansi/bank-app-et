package io.etranzact.BankApp.api.controller;

import io.etranzact.BankApp.app.dto.customer.CreateCustomerRequestModel;
import io.etranzact.BankApp.app.dto.customer.CustomerDto;
import io.etranzact.BankApp.app.dto.customer.UpdateCustomerRequestModel;
import io.etranzact.BankApp.app.service.customer.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController()
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;


    @PostMapping("/")
    public ResponseEntity<CustomerDto> createCustomer(@RequestBody CreateCustomerRequestModel createCustomerRequestModel) {
        return new ResponseEntity<>(customerService.createCustomer(createCustomerRequestModel), HttpStatus.CREATED);
    }


    @GetMapping("/{customerId}")
    public ResponseEntity<CustomerDto> getCustomer(@PathVariable String customerId) {
        return new ResponseEntity<>(customerService.getCustomer(customerId), HttpStatus.OK);
    }

}


//repo