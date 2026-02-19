package com.expensetracker.service;

import com.expensetracker.model.AppUser;

import java.util.List;

public interface AdminService {
    List<AppUser> getAllUsers();
}
