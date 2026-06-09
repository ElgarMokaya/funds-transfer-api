package com.api.fundstransfer.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

import java.math.BigDecimal;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TransactionRequest {
    @NotBlank
    private String fromAccount;
    @NotBlank
    private String toAccount;
    @PositiveOrZero
    private BigDecimal amount;
}
