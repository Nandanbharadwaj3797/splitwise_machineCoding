package com.example.splitwise.controllers;

import com.example.splitwise.dto.ExpenseRequestDTO;
import com.example.splitwise.models.Expense;
import com.example.splitwise.services.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;

    @PostMapping("/add")
    public ResponseEntity<Expense> addExpense(@RequestBody ExpenseRequestDTO request) {
        Expense saved = expenseService.addExpenseWithStrategy(
                request.getExpense(),
                request.getPaidMap(),
                request.getPercentageMap()
        );
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Expense>> getUserExpenses(@PathVariable Long userId) {
        return ResponseEntity.ok(expenseService.getUserExpenses(userId));
    }
}
