package com.example.splitwise.services;


import com.example.splitwise.models.Expense;
import com.example.splitwise.models.ExpenseGroup;
import com.example.splitwise.models.Split;
import com.example.splitwise.models.User;
import com.example.splitwise.repositories.ExpenseGroupRepository;
import com.example.splitwise.repositories.ExpenseRepository;
import com.example.splitwise.repositories.SplitRepository;
import com.example.splitwise.repositories.UserRepository;
import com.example.splitwise.services.strategies.split.SplitStrategy;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ExpenseService implements IExpenseService {

    private final ExpenseRepository expenseRepo;
    private final SplitRepository splitRepo;
    private final UserRepository userRepo;
    private final ExpenseGroupRepository groupRepo;
    private final Map<String, SplitStrategy> strategyMap;


    public ExpenseService(
            ExpenseRepository expenseRepo,
            SplitRepository splitRepo,
            UserRepository userRepo,
            ExpenseGroupRepository groupRepo,
            Map<String, SplitStrategy> strategyMap
    ) {
        this.expenseRepo = expenseRepo;
        this.splitRepo = splitRepo;
        this.userRepo = userRepo;
        this.groupRepo = groupRepo;
        this.strategyMap = strategyMap;
    }


    public Expense addExpenseWithStrategy(Expense expense, Map<Long, Double> paidMap, Map<Long, Double> percentageMap) {
        List<User> users;

        if (expense.getGroup() != null && expense.getGroup().getId() != null) {
            ExpenseGroup group = groupRepo.findById(expense.getGroup().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Group not found"));
            users = group.getMembers();
            expense.setGroup(group); // Replace with managed entity
        } else if (expense.getUserIds() != null && !expense.getUserIds().isEmpty()) {
            users = userRepo.findAllById(expense.getUserIds());
        } else {
            throw new IllegalArgumentException("Expense must involve a group or user list");
        }

        expense = expenseRepo.save(expense);

        SplitStrategy strategy = strategyMap.get(expense.getSplitType().name());
        if (strategy == null) throw new IllegalArgumentException("Unsupported split type");

        List<Split> splits = strategy.calculateSplits(expense, users, paidMap, percentageMap);
        splitRepo.saveAll(splits);
        expense.setSplits(splits);

        return expense;
    }

    public List<Expense> getUserExpenses(Long userId) {
        return expenseRepo.findAll().stream()
                .filter(e -> e.getSplits().stream().anyMatch(s -> s.getUser().getId().equals(userId)))
                .collect(Collectors.toList());
    }
}