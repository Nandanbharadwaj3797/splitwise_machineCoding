package com.example.splitwise.services;

import com.example.splitwise.models.Expense;

import java.util.List;
import java.util.Map;

public interface IExpenseService {

    Expense addExpenseWithStrategy(Expense expense, Map<Long, Double> paidMap, Map<Long, Double> percentageMap);

    List<Expense> getUserExpenses(Long userId);

}