package com.example.rewards.repository;

import com.example.rewards.model.Transaction;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public class TransactionRepository {

    private final List<Transaction> transactions = List.of(
            new Transaction(1, "C001", "Ava Johnson", LocalDate.of(2026, 1, 5), BigDecimal.valueOf(120.00)),
            new Transaction(2, "C001", "Ava Johnson", LocalDate.of(2026, 1, 21), BigDecimal.valueOf(75.25)),
            new Transaction(3, "C001", "Ava Johnson", LocalDate.of(2026, 2, 10), BigDecimal.valueOf(55.00)),
            new Transaction(4, "C001", "Ava Johnson", LocalDate.of(2026, 3, 18), BigDecimal.valueOf(200.00)),

            new Transaction(5, "C002", "Ben Miller", LocalDate.of(2026, 1, 2), BigDecimal.valueOf(49.99)),
            new Transaction(6, "C002", "Ben Miller", LocalDate.of(2026, 2, 14), BigDecimal.valueOf(100.00)),
            new Transaction(7, "C002", "Ben Miller", LocalDate.of(2026, 2, 22), BigDecimal.valueOf(130.00)),
            new Transaction(8, "C002", "Ben Miller", LocalDate.of(2026, 3, 11), BigDecimal.valueOf(80.00)),

            new Transaction(9, "C003", "Chloe Patel", LocalDate.of(2026, 1, 9), BigDecimal.valueOf(250.00)),
            new Transaction(10, "C003", "Chloe Patel", LocalDate.of(2026, 2, 3), BigDecimal.valueOf(51.00)),
            new Transaction(11, "C003", "Chloe Patel", LocalDate.of(2026, 3, 27), BigDecimal.valueOf(110.50)),
            new Transaction(12, "C003", "Chloe Patel", LocalDate.of(2026, 3, 30), BigDecimal.valueOf(45.00))
    );

    public List<Transaction> findAll() {
        return transactions;
    }
}
