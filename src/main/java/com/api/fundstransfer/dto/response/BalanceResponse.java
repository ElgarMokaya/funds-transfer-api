package com.api.fundstransfer.dto.response;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BalanceResponse {
    private String name;
    private String accountNumber;
    private BigDecimal balance;
}
