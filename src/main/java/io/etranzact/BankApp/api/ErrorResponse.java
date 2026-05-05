package io.etranzact.BankApp.api;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ErrorResponse<T> {
    private int statusCode;
    private String message;
    private T data;
}
