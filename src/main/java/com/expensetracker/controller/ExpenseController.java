package com.expensetracker.controller;

import com.expensetracker.model.Expense;
import com.expensetracker.service.ExpenseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {
    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @GetMapping
    public ResponseEntity<List<Expense>> getAllExpenses() {
        return ResponseEntity.ok(expenseService.getAllExpenses());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Optional<Expense>> getExpenseById(@PathVariable Long id) {
        return ResponseEntity.ok(expenseService.getExpenseById(id));
    }

    @GetMapping("/categories")
    public ResponseEntity<List<String>> getAllCategories() {
        List<String> categories = expenseService.getAllCategories();
        if(categories.isEmpty()) return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
        return ResponseEntity.ok(categories);
    }
    @GetMapping("/day/{date}")
    public ResponseEntity<List<Expense>> getExpensesByDate(@PathVariable("date") String date) {
        return ResponseEntity.ok(expenseService.getExpensesByDay(date));
    }
    @GetMapping("/categories/{category}")
    public ResponseEntity<List<Expense>> getExpensesByCategoryAndMonth(@PathVariable("category") String category) {
        return ResponseEntity.ok(expenseService.getExpensesByCategory(category));
    }
    @GetMapping("/categories/{category}/month")
    public ResponseEntity<List<Expense>> getExpensesByCategoryAndMonth(@PathVariable("category") String category, @RequestParam("month") String month) {
        return ResponseEntity.ok(expenseService.getExpensesByCategoryAndMonth(category, month));
    }

    @PostMapping
    public ResponseEntity<Expense> addExpense(@RequestBody Expense expense) {
        return new ResponseEntity<>(expenseService.addExpense(expense), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Expense> updateExpense(@PathVariable("id") Long id, @RequestBody Expense expense) {
        expense.setId(id);
        boolean isUpdated = expenseService.updateExpense(expense);
        if (isUpdated) return new ResponseEntity<>(expense, HttpStatus.CREATED);
        else return new ResponseEntity<>(expense, HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(@PathVariable("id") Long id) {
        boolean isUpdated = expenseService.deleteExpense(id);
        if (isUpdated) return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        else return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

}
