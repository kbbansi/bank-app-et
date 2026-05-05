package io.etranzact.BankApp.app.dto.accountaction;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AccountActionRequestModel {
    private String accountNumber;
    private String customerId;
    private BigDecimal amount;
    private String transactionType;
    private String description;
}
