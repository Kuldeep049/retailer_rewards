package com.example.rewards.service;

import com.example.rewards.dto.CustomerRewardResponse;
import com.example.rewards.repository.TransactionRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RewardServiceTest {

    private final RewardService rewardService = new RewardService(new TransactionRepository());

    @Test
    void calculatesPointsForRewardThresholds() {
        assertThat(rewardService.calculatePoints(BigDecimal.valueOf(49.99))).isZero();
        assertThat(rewardService.calculatePoints(BigDecimal.valueOf(50.00))).isZero();
        assertThat(rewardService.calculatePoints(BigDecimal.valueOf(75.25))).isEqualTo(25);
        assertThat(rewardService.calculatePoints(BigDecimal.valueOf(100.00))).isEqualTo(50);
        assertThat(rewardService.calculatePoints(BigDecimal.valueOf(120.00))).isEqualTo(90);
    }

    @Test
    void calculatesMonthlyAndTotalRewardsForSeedData() {
        List<CustomerRewardResponse> rewards = rewardService.calculateRewards();

        assertThat(rewards).hasSize(3);

        CustomerRewardResponse ava = rewards.get(0);
        assertThat(ava.customerId()).isEqualTo("C001");
        assertThat(ava.monthlyRewards())
                .extracting("month", "points")
                .containsExactly(
                        org.assertj.core.groups.Tuple.tuple("2026-01", 115),
                        org.assertj.core.groups.Tuple.tuple("2026-02", 5),
                        org.assertj.core.groups.Tuple.tuple("2026-03", 250)
                );
        assertThat(ava.totalPoints()).isEqualTo(370);
    }
}
