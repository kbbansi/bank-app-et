package io.etranzact.BankApp.app.dto.transactionhistory;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TransactionHistoryDto {

    private String transactionID;
    private String accountNumber;
    private String customerId;
    private BigDecimal amount;
    private String transactionType;
    private LocalDateTime transactionDate;

}
