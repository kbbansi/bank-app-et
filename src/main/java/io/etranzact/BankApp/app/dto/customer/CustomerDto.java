package io.etranzact.BankApp.app.dto.customer;

import java.math.BigDecimal;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CustomerDto {
    private Long id; ///don't want to do this
    private String customerId;
    private String title;
    private String firstName;
    private String lastName;
    private String otherNames;
    private String email;
    private String phoneNumber;
    private String address;
    private BigDecimal currentBalance;
    private BigDecimal availableBalance;
    private String accountType;
}
