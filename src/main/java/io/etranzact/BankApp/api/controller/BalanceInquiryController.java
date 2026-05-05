package io.etranzact.BankApp.api.controller;

import io.etranzact.BankApp.app.dto.customeraccount.BalanceDto;
import io.etranzact.BankApp.app.service.BalanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/balance")
public class BalanceInquiryController {

    @Autowired
    private BalanceService balanceService;

    @GetMapping("/{customerId}/{accountNumber}")
    public ResponseEntity<BalanceDto> getBalance(@PathVariable String customerId, @PathVariable String accountNumber) {
        return new ResponseEntity<>(balanceService.getBalance(customerId, accountNumber), HttpStatus.OK);
    }
}
