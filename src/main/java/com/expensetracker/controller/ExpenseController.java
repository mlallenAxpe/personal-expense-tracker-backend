package com.expensetracker.controller;

import com.expensetracker.model.AppUser;
import com.expensetracker.model.Expense;
import com.expensetracker.service.ExpenseService;
import com.expensetracker.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {
    private final ExpenseService expenseService;
    private final UserService userService;

    private Long getUserId(Authentication authentication) {
        String username = authentication.getName();
        AppUser user = userService.findByUsername(username);
        return user.getId();
    }

    public ExpenseController(ExpenseService expenseService, UserService userService) {
        this.expenseService = expenseService;
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<Expense>> getAllUserExpenses(Authentication authentication) {
        return ResponseEntity.ok(expenseService.getAllUserExpenses(getUserId(authentication)));
    }
    @GetMapping("/{id}")
    public ResponseEntity<Optional<Expense>> getExpenseById(@PathVariable Long id, Authentication authentication) {
        return ResponseEntity.ok(expenseService.getExpenseById(id, getUserId(authentication)));
    }

    @GetMapping("/categories")
    public ResponseEntity<List<String>> getAllExpenseCategories(Authentication authentication) {
        List<String> categories = expenseService.getAllExpenseCategories(getUserId(authentication));
        if(categories.isEmpty()) return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
        return ResponseEntity.ok(categories);
    }
    @GetMapping("/day/{date}")
    public ResponseEntity<List<Expense>> getExpensesByDate(@PathVariable("date") String date, Authentication authentication) {
        List<Expense> expenses = expenseService.getExpensesByDay(date, getUserId(authentication));
        return ResponseEntity.ok(expenses);
    }
    @GetMapping("/categories/{category}")
    public ResponseEntity<List<Expense>> getExpensesByCategory(@PathVariable("category") String category, Authentication authentication) {
        return ResponseEntity.ok(expenseService.getExpensesByCategory(category, getUserId(authentication)));
    }
    @GetMapping("/categories/{category}/month")
    public ResponseEntity<List<Expense>> getExpensesByCategoryAndMonth(@PathVariable("category") String category,
                                                                       @RequestParam("month") String month,
                                                                       Authentication authentication) {
        return ResponseEntity.ok(expenseService.getExpensesByCategoryAndMonth(category, month, getUserId(authentication)));
    }

    @PostMapping
    public ResponseEntity<Expense> addExpense(@RequestBody Expense expense, Authentication authentication) {
        return new ResponseEntity<>(expenseService.addExpense(expense, getUserId(authentication)), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Expense> updateExpense(@PathVariable("id") Long id, @RequestBody Expense expense, Authentication authentication) {
        expense.setId(id);
        boolean isUpdated = expenseService.updateExpense(expense, getUserId(authentication));
        if (isUpdated) return new ResponseEntity<>(expense, HttpStatus.CREATED);
        else return new ResponseEntity<>(expense, HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(@PathVariable("id") Long id, Authentication authentication) {
        boolean isUpdated = expenseService.deleteExpense(id, getUserId(authentication));
        if (isUpdated) return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        else return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

}
