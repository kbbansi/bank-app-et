package io.etranzact.BankApp.app.dto.customeraccount;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateCustomerAccountRequestModel {
    @NotNull(message = "Customer ID is required")
    private String customerId;

    @NotNull(message = "Account type is required. Choose between 'SAVINGS' or 'CURRENT'")
    private String accountType;

    @NotNull(message = "Starting balance is required")
    @Min(value = 50, message = "Starting balance must not be less than GHS50.00")
    private BigDecimal startingBalance;
}
