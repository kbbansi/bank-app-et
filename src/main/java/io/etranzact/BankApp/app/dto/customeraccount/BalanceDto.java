package io.etranzact.BankApp.app.dto.customeraccount;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BalanceDto {
    private String accountNumber;
    private String customerId;
    private BigDecimal currentBalance;
    private BigDecimal availableBalance;
}
