package com.expensetracker;

import com.expensetracker.model.Expense;
import com.expensetracker.utils.ExpenseDataLoader;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class Main implements CommandLineRunner {
    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
//        List<Expense> expenses = ExpenseDataLoader.getExpenses();
//        expenses.forEach(System.out::println);
        System.out.println("Everything's ready!");
    }
}