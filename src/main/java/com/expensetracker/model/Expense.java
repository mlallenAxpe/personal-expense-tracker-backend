package com.expensetracker.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class Expense {
    @JsonProperty("id")
    private Long id;
    @JsonProperty("expenseType")
    private Integer expenseType;
    @JsonProperty("date")
    private String date;
    @JsonProperty("amount")
    private double amount;
    @JsonProperty("category")
    private String category;
    @JsonProperty("account")
    private String account;
    @JsonProperty("note")
    private String note;
}
