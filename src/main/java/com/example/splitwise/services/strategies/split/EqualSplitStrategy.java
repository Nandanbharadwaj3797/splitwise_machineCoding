package com.example.splitwise.services.strategies.split;


import com.example.splitwise.models.Expense;
import com.example.splitwise.models.Split;
import com.example.splitwise.models.User;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component("EQUAL")
public class EqualSplitStrategy implements SplitStrategy {

    @Override
    public List<Split> calculateSplits(
            Expense expense,
            List<User> users,
            Map<Long, Double> paidMap,
            Map<Long, Double> percentageMap
    ) {
        if (users == null || users.isEmpty()) {
            throw new IllegalArgumentException("Users list cannot be empty");
        }

        double totalAmount = expense.getTotalAmount();
        double equalShare = totalAmount / users.size();

        List<Split> splits = new ArrayList<>();

        for (User user : users) {
            double paid = paidMap.get(user.getId()) != null ? paidMap.getOrDefault(user.getId(), 0.0) : 0.0;
            splits.add(new Split(expense, user, paid, equalShare));
        }

        return splits;
    }
}