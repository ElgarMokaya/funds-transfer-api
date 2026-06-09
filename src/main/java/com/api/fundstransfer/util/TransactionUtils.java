package com.api.fundstransfer.util;

import lombok.experimental.UtilityClass;

import java.math.BigDecimal;

@UtilityClass
public class TransactionUtils {
    public BigDecimal debit(
            BigDecimal balance,
            BigDecimal amount) {

        return balance.subtract(amount);
    }

    public BigDecimal credit(
            BigDecimal balance,
            BigDecimal amount) {

        return balance.add(amount);
    }
}
