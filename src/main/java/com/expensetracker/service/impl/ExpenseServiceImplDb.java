package com.expensetracker.service.impl;

import com.expensetracker.ExpenseRepository;
import com.expensetracker.model.Expense;
import com.expensetracker.service.ExpenseService;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Profile("db")
public class ExpenseServiceImplDb implements ExpenseService {

    private final ExpenseRepository expenseRepository;

    public ExpenseServiceImplDb(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    @Override
    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    @Override
    public Optional<Expense> getExpenseById(Long id) {
        return expenseRepository.findById(id);
    }

    @Override
    public List<Expense> getExpensesByDay(String date) {
        return expenseRepository.findAll().stream().filter(expense -> expense.getDate().equals(date)).toList();
    }

    @Override
    public List<Expense> getExpensesByCategory(String category) {
        return expenseRepository.findAll().stream().filter(expense -> expense.getCategory().equals(category)).toList();
    }

    @Override
    public List<Expense> getExpensesByCategoryAndMonth(String category, String month) {
        return expenseRepository.findAll().stream().filter(expense ->
                expense.getCategory().equals(category) && expense.getDate().startsWith(month)).toList();
    }

    @Override
    public List<String> getAllCategories() {
        return expenseRepository.findAll().stream().map(Expense::getCategory).distinct().toList();
    }

    @Override
    public Expense addExpense(Expense expense) {
        return expenseRepository.save(expense);
    }

    @Override
    public boolean updateExpense(Expense updatedExpense) {
        if(expenseRepository.existsById(updatedExpense.getId())) {
            expenseRepository.save(updatedExpense);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteExpense(Long id) {
        if(expenseRepository.existsById(id)) {
            expenseRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
