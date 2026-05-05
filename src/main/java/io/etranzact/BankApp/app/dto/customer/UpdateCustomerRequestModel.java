package io.etranzact.BankApp.app.dto.customer;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UpdateCustomerRequestModel {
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
}
