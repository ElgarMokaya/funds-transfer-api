package com.api.fundstransfer.dto.request;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CustomerRequest {
    @NotBlank(message = "customer name is required")
    private String name;
    @NotBlank(message = "Phone number is required")
    @Pattern(
            regexp = "^(254|0)[17]\\d{8}$",
            message = "Invalid Kenyan phone number"
    )
    private String phoneNumber;
    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;
    @NotBlank(message = "account number  is required")
    private String accountNumber;
    private BigDecimal balance;
}
