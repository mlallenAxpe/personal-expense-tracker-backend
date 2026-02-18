package com.expensetracker.service.impl;

import com.expensetracker.model.Expense;
import com.expensetracker.service.ExpenseService;
import com.expensetracker.utils.ExpenseDataLoader;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
@Profile("json")
public class ExpenseServiceImpl implements ExpenseService {
    //private static final AtomicLong idCounter =
    //       new AtomicLong(
    //                ExpenseDataLoader.getExpenses().stream().max(Comparator.comparing(Expense::getId)).get().getId()
    //        );
    private static final AtomicLong idCounter = new AtomicLong();

    @Override
    public List<Expense> getAllExpenses() {
        return ExpenseDataLoader.getExpenses();
    }

    @Override
    public Optional<Expense> getExpenseById(Long id) {
        return ExpenseDataLoader.getExpenses().stream()
                .filter(expense -> expense.getId().equals(id))
                .findFirst();
    }

    @Override
    public List<Expense> getExpensesByDay(String date) {
        return ExpenseDataLoader.getExpenses().stream().filter(expense -> expense.getDate().equals(date)).toList();
    }

    @Override
    public List<Expense> getExpensesByCategory(String category) {
        return ExpenseDataLoader.getExpenses().stream().filter(expense ->
                        expense.getCategory().equalsIgnoreCase(category))
                .toList();
    }

    @Override
    public List<Expense> getExpensesByCategoryAndMonth(String category, String month) {
        return ExpenseDataLoader.getExpenses().stream().filter(expense ->
                expense.getDate().startsWith(month)
                        && expense.getCategory().equalsIgnoreCase(category))
                .toList();
    }

    @Override
    public List<String> getAllCategories() {
        return ExpenseDataLoader.getExpenses().stream().map(Expense::getCategory).distinct().toList();
    }

    @Override
    public Expense addExpense(Expense expense) {
        expense.setId(idCounter.incrementAndGet());
        ExpenseDataLoader.getExpenses().add(expense);
        return expense;
    }

    @Override
    public boolean updateExpense(Expense expense) {
        Optional<Expense> existingExpense = getExpenseById(expense.getId());
        if (existingExpense.isPresent()){
            ExpenseDataLoader.getExpenses().remove(existingExpense.get());
            ExpenseDataLoader.getExpenses().add(expense);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteExpense(Long id) {
        Optional<Expense> existingExpense = getExpenseById(id);
        if (existingExpense.isPresent()) {
            ExpenseDataLoader.getExpenses().remove(existingExpense.get());
            return true;
        }
        return false;
    }
}
