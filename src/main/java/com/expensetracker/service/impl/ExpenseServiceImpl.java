package com.expensetracker.service.impl;

import com.expensetracker.model.AppUser;
import com.expensetracker.model.Expense;
import com.expensetracker.repository.ExpenseRepository;
import com.expensetracker.service.ExpenseService;
import com.expensetracker.service.UserService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
@Profile("db")
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final UserService userService;

    public ExpenseServiceImpl(ExpenseRepository expenseRepository, UserService userService) {
        this.expenseRepository = expenseRepository;
        this.userService = userService;
    }

    private static final AtomicLong idCounter = new AtomicLong();

    @Override
    public List<Expense> getAllUserExpenses(Long userId) {
        return expenseRepository.findByUserIdOrderByDateDesc(userId);
    }

    @Override
    public Optional<Expense> getExpenseById(Long id, Long userId) {
        return expenseRepository.findByIdAndUserId(id, userId)
                .stream().findFirst();
    }

    @Override
    public List<Expense> getExpensesByDay(String date, Long userId) {
        return expenseRepository.findByUserIdOrderByDateDesc(userId)
                .stream().filter(expense -> expense.getDate().equals(date)).toList();
    }

    @Override
    public List<Expense> getExpensesByCategory(String category, Long userId) {
        return expenseRepository.findByUserIdOrderByDateDesc(userId)
                .stream().filter(expense ->
                        expense.getCategory().equalsIgnoreCase(category))
                .toList();
    }

    @Override
    public List<Expense> getExpensesByCategoryAndMonth(String category, String month, Long userId) {
        return expenseRepository.findByUserIdOrderByDateDesc(userId)
                .stream().filter(expense ->
                expense.getDate().startsWith(month)
                        && expense.getCategory().equalsIgnoreCase(category))
                .toList();
    }

    @Override
    public List<String> getAllExpenseCategories(Long userId) {
        return expenseRepository.findByUserIdOrderByDateDesc(userId)
                .stream().map(Expense::getCategory).distinct().toList();
    }

    @Override
    public Expense addExpense(Expense expense, Long userId) throws RuntimeException {
        Optional<AppUser> userOptional = userService.findUserById(userId);
        if(userOptional.isPresent()) {
            AppUser user = userOptional.get();
            expense.setUser(user);
            return expenseRepository.save(expense);
        } else {
            throw new RuntimeException("User not found");
        }

    }

    @Override
    public boolean updateExpense(Expense updatedExpense, Long userId) {
        Optional<Expense> existingExpense =
                expenseRepository.findByIdAndUserId(updatedExpense.getId(), userId);
        if (existingExpense.isPresent()){
            updatedExpense.setUser(existingExpense.get().getUser());
            expenseRepository.save(updatedExpense);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteExpense(Long id, Long userId) {
        Optional<Expense> existingExpense =
                expenseRepository.findByIdAndUserId(id, userId);
        if (existingExpense.isPresent()) {
            expenseRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
