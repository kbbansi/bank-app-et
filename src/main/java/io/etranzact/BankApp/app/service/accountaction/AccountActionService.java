package io.etranzact.BankApp.app.service.accountaction;

import io.etranzact.BankApp.app.dto.accountaction.AccountActionDto;
import io.etranzact.BankApp.app.dto.accountaction.AccountActionRequestModel;
import io.etranzact.BankApp.app.util.IdGenUtil;
import io.etranzact.BankApp.domain.entity.TransactionHistory;
import io.etranzact.BankApp.domain.enums.TransactionType;
import io.etranzact.BankApp.domain.repo.CustomerAccountRepo;
import io.etranzact.BankApp.domain.repo.CustomerEntityRepo;
import io.etranzact.BankApp.domain.repo.TransactionHistoryRepo;
import io.etranzact.BankApp.exceptions.GeneralException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AccountActionService {

    @Autowired
    TransactionHistoryRepo transactionHistoryRepo;

    @Autowired
    CustomerEntityRepo customerEntityRepo;

    @Autowired
    CustomerAccountRepo accountEntityRepo;


    public AccountActionDto process(AccountActionRequestModel request) {
        if(request.getTransactionType().equals("DEBIT")) {
            return processDebit(request);
        }

        if(request.getTransactionType().equals("CREDIT")) {
            return processCredit(request);
        }

        throw new IllegalArgumentException("Invalid transaction type");
    }


    private AccountActionDto processDebit(AccountActionRequestModel request) {
        // verify customer and customer account
        var customerEntity = customerEntityRepo.findByCustomerID(request.getCustomerId()).orElseThrow(() -> new GeneralException("Customer not found"));
        var accountEntity = accountEntityRepo.findByAccountNumber(request.getAccountNumber()).orElseThrow(() -> new GeneralException("Account not found"));

        // check available balance is greater than the amount
        if(accountEntity.getAvailableBalance().compareTo(request.getAmount()) < 0) {
            throw new GeneralException("Insufficient balance");
        }

        // update current balance
        accountEntity.setCurrentBalance(accountEntity.getCurrentBalance().subtract(request.getAmount()));

        //proceed with debit
        accountEntity.setAvailableBalance(accountEntity.getAvailableBalance().subtract(request.getAmount()));


        // save changes
        accountEntityRepo.save(accountEntity);

        // write to transaction history
        var txnID = IdGenUtil.generateTransactionId();
        var message = request.getAmount() + " debited from account " + accountEntity.getAccountNumber();

        var transactionHistory = TransactionHistory.builder()
                .transactionId(txnID)
                .account(accountEntity)
                .customer(customerEntity)
                .transactionAmount(request.getAmount())
                .transactionType(TransactionType.DEBIT)
                .transactionDescription(message)
                .transactionDate(LocalDateTime.now())
                .build();

        transactionHistoryRepo.save(transactionHistory);


        return AccountActionDto.builder()
                .accountNumber(accountEntity.getAccountNumber())
                .customerId(customerEntity.getCustomerID())
                .amount(request.getAmount())
                .transactionType("DEBIT")
                .transactionId(txnID)
                .transactionDate(transactionHistory.getTransactionDate())
                .status("SUCCESS")
                .message(message)
                .build();

    }

    private AccountActionDto processCredit(AccountActionRequestModel request) {
        // verify customer and customer account
        var customerEntity = customerEntityRepo.findByCustomerID(request.getCustomerId()).orElseThrow(() -> new GeneralException("Customer not found"));
        var accountEntity = accountEntityRepo.findByAccountNumber(request.getAccountNumber()).orElseThrow(() -> new GeneralException("Account not found"));

        //update current and available balance
        accountEntity.setCurrentBalance(accountEntity.getCurrentBalance().add(request.getAmount()));
        accountEntity.setAvailableBalance(accountEntity.getAvailableBalance().add(request.getAmount()));

        accountEntityRepo.save(accountEntity);

        //write to transaction history
        var txnID = IdGenUtil.generateTransactionId();
        var message = request.getAmount() + " credited to account " + accountEntity.getAccountNumber();
        var transactionHistory = TransactionHistory.builder()
                .transactionId(txnID)
                .account(accountEntity)
                .customer(customerEntity)
                .transactionAmount(request.getAmount())
                .transactionType(TransactionType.CREDIT)
                .transactionDescription(message)
                .transactionDate(LocalDateTime.now())
                .build();

        transactionHistoryRepo.save(transactionHistory);

        return AccountActionDto.builder()
                .accountNumber(accountEntity.getAccountNumber())
                .customerId(customerEntity.getCustomerID())
                .amount(request.getAmount())
                .transactionType("CREDIT")
                .transactionId(txnID)
                .transactionDate(transactionHistory.getTransactionDate())
                .status("SUCCESS")
                .message(message)
                .build();

    }



}
