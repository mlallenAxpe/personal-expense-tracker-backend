package com.expensetracker.service;

import com.expensetracker.model.Expense;

import java.util.List;
import java.util.Optional;

public interface ExpenseService {
    List<Expense> getAllExpenses();
    Optional<Expense> getExpenseById(Long id);
    List<Expense> getExpensesByDay(String date);
    List<Expense> getExpensesByCategory(String category);
    List<Expense> getExpensesByCategoryAndMonth(String category, String month);
    List<String> getAllCategories();
    Expense addExpense(Expense expense);
    boolean updateExpense(Expense expense);
    boolean deleteExpense(Long id);
}
