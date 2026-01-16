package com.example.splitwise.services.strategies.split;

import com.example.splitwise.models.Expense;
import com.example.splitwise.models.Split;
import com.example.splitwise.models.User;

import java.util.List;
import java.util.Map;

public interface SplitStrategy {
    List<Split> calculateSplits(
            Expense expense,
            List<User> users,
            Map<Long, Double> paidMap,
            Map<Long, Double> percentageMap
    );
}