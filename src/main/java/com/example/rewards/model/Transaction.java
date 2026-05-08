package com.example.rewards.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Transaction(
        long id,
        String customerId,
        String customerName,
        LocalDate purchaseDate,
        BigDecimal amount
) {
}
