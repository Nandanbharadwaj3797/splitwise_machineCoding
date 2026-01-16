package com.example.splitwise.services.strategies.split;


import com.example.splitwise.models.Expense;
import com.example.splitwise.models.Split;
import com.example.splitwise.models.User;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
@Component("PERCENTAGE")
public class PercentageSplitStrategy implements SplitStrategy {

    @Override
    public List<Split> calculateSplits(
            Expense expense,
            List<User> users,
            Map<Long, Double> paidMap,
            Map<Long, Double> percentageMap
    ) {
        if (users == null || users.isEmpty()) {
            throw new IllegalArgumentException("Split participants cannot be empty");
        }

        return users.stream()
                .map(user -> {
                    double percent = percentageMap.getOrDefault(user.getId(), 0.0);
                    double owed = (percent / 100.0) * expense.getTotalAmount();
                    return new Split(expense, user, paidMap.getOrDefault(user.getId(), 0.0), owed);
                })
                .collect(Collectors.toList());
    }
}