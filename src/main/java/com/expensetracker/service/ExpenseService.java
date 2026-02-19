package com.expensetracker.service;

import com.expensetracker.model.Expense;

import java.util.List;
import java.util.Optional;

public interface ExpenseService {
    List<Expense> getAllUserExpenses(Long userId);
    Optional<Expense> getExpenseById(Long id, Long userId);
    List<Expense> getExpensesByDay(String date, Long userId);
    List<Expense> getExpensesByCategory(String category, Long userId);
    List<Expense> getExpensesByCategoryAndMonth(String category, String month, Long userId);
    List<String> getAllExpenseCategories(Long userId);
    Expense addExpense(Expense expense, Long userId);
    boolean updateExpense(Expense expense, Long userId);
    boolean deleteExpense(Long id, Long userId);
}
