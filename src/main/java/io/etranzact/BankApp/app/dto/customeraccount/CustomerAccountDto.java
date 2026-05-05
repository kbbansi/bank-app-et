package io.etranzact.BankApp.app.dto.customeraccount;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CustomerAccountDto {
    private String customerId;
    private String accountNumber;
    private String accountType; ///do we need that extra step to perform the conversion?
    private BigDecimal currentBalance;
    private BigDecimal availableBalance;
}
