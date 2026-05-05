package io.etranzact.BankApp.app.service.transactionhistory;

import io.etranzact.BankApp.app.dto.transactionhistory.TransactionHistoryDto;
import io.etranzact.BankApp.app.util.TransactionHistoryUtil;
import io.etranzact.BankApp.domain.repo.CustomerEntityRepo;
import io.etranzact.BankApp.domain.repo.TransactionHistoryRepo;
import io.etranzact.BankApp.exceptions.GeneralException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionHistoryService {

    @Autowired
    private TransactionHistoryRepo transactionHistoryRepo;

    @Autowired
    private CustomerEntityRepo customerEntityRepo;


    /// paginate.....
    public List<TransactionHistoryDto> getTransactionHistory(String customerId) {
        var customerEntity = customerEntityRepo.findByCustomerID(customerId).orElseThrow(() -> new GeneralException("Customer not found"));

        return transactionHistoryRepo.findByCustomerId(customerEntity.getId())
                .stream()
                .map(TransactionHistoryUtil::getTransactionHistoryDto)
                .toList();

    }
}
