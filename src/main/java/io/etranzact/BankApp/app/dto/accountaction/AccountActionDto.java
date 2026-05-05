package io.etranzact.BankApp.app.dto.accountaction;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AccountActionDto {
    private String accountNumber;
    private String customerId;
    private BigDecimal amount;
    private String transactionType;
    private String transactionId;
    private LocalDateTime transactionDate;
    private String status;
    private String message;
}
