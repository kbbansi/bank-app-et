package io.etranzact.BankApp.api.controller;

import io.etranzact.BankApp.app.dto.transactionhistory.TransactionHistoryDto;
import io.etranzact.BankApp.app.service.transactionhistory.TransactionHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/transaction-history")
public class TransactionHistoryController {

    @Autowired
    private TransactionHistoryService transactionHistoryService;

    @GetMapping("/{customerId}")
    public ResponseEntity<List<TransactionHistoryDto>> getTransactionHistory(@PathVariable String customerId) {
        return new ResponseEntity<>(transactionHistoryService.getTransactionHistory(customerId), HttpStatus.OK);
    }
}
