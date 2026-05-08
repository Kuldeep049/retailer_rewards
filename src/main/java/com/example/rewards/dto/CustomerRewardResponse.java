package com.example.rewards.dto;

import java.util.List;

public record CustomerRewardResponse(
        String customerId,
        String customerName,
        List<MonthlyRewardResponse> monthlyRewards,
        int totalPoints
) {
}
