package io.etranzact.BankApp.app.dto.customeraccount;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateCustomerAccountRequestModel {
    @NotNull(message = "Account type is required. Choose between 'SAVINGS' or 'CURRENT'")
    private String accountType; ///the intention here is that we can upgrade a customer account type from savings to current
}
