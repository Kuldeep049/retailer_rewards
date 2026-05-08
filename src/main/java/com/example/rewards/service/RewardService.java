package com.example.rewards.service;

import com.example.rewards.dto.CustomerRewardResponse;
import com.example.rewards.dto.MonthlyRewardResponse;
import com.example.rewards.model.Transaction;
import com.example.rewards.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class RewardService {

    private static final BigDecimal FIRST_REWARD_THRESHOLD = BigDecimal.valueOf(50);
    private static final BigDecimal SECOND_REWARD_THRESHOLD = BigDecimal.valueOf(100);
    private static final DateTimeFormatter MONTH_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM");

    private final TransactionRepository transactionRepository;

    public RewardService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public List<CustomerRewardResponse> calculateRewards() {
        return transactionRepository.findAll().stream()
                .collect(Collectors.groupingBy(
                        Transaction::customerId,
                        LinkedHashMap::new,
                        Collectors.toList()
                ))
                .entrySet()
                .stream()
                .map(entry -> buildCustomerReward(entry.getKey(), entry.getValue()))
                .sorted(Comparator.comparing(CustomerRewardResponse::customerId))
                .toList();
    }

    public int calculatePoints(BigDecimal amount) {
        BigDecimal wholeDollarAmount = amount.setScale(0, RoundingMode.DOWN);

        if (wholeDollarAmount.compareTo(FIRST_REWARD_THRESHOLD) <= 0) {
            return 0;
        }

        BigDecimal pointsBetween50And100 = wholeDollarAmount.min(SECOND_REWARD_THRESHOLD)
                .subtract(FIRST_REWARD_THRESHOLD);
        BigDecimal pointsOver100 = wholeDollarAmount.compareTo(SECOND_REWARD_THRESHOLD) > 0
                ? wholeDollarAmount.subtract(SECOND_REWARD_THRESHOLD).multiply(BigDecimal.valueOf(2))
                : BigDecimal.ZERO;

        return pointsBetween50And100.add(pointsOver100).intValue();
    }

    private CustomerRewardResponse buildCustomerReward(String customerId, List<Transaction> transactions) {
        String customerName = transactions.get(0).customerName();

        Map<YearMonth, Integer> monthlyRewards = transactions.stream()
                .collect(Collectors.groupingBy(
                        transaction -> YearMonth.from(transaction.purchaseDate()),
                        LinkedHashMap::new,
                        Collectors.summingInt(transaction -> calculatePoints(transaction.amount()))
                ));

        List<MonthlyRewardResponse> monthlyResponses = monthlyRewards.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByKey())
                .map(entry -> new MonthlyRewardResponse(entry.getKey().format(MONTH_FORMATTER), entry.getValue()))
                .toList();

        int totalPoints = monthlyResponses.stream()
                .mapToInt(MonthlyRewardResponse::points)
                .sum();

        return new CustomerRewardResponse(customerId, customerName, monthlyResponses, totalPoints);
    }
}
