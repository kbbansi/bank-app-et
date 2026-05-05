package io.etranzact.BankApp.app.dto.customer;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateCustomerRequestModel {

    @NotNull(message = "First name is required")
    @Size(min = 2, message = "First name must be at least 2 characters long")
    private String firstName;

    @NotNull(message = "Last name is required")
    @Size(min = 2, message = "Last name must be at least 2 characters long")
    private String lastName;

    private String email;

    @NotNull(message = "Phone number is required")
    @Size(min = 10, max = 10, message = "Phone number must not be more or less than 10 characters long")
    private String phoneNumber;

    @NotNull(message = "Address is required")
    @Size(min = 2, message = "Address must be at least 2 characters long")
    private String address;

    private String otherNames;
    private String title;

    @NotNull(message = "Starting balance is required")
    @Min(value = 50, message = "Starting balance must not be less than GHS50.00")
    private BigDecimal startingBalance;

    @NotNull(message = "Account type is required. Choose between 'SAVINGS' or 'CURRENT'")
    private String accountType; /// we will use AccountType.fromString and throw when invalid
}
