package com.expensetracker.service.impl;

import com.expensetracker.model.AppUser;
import com.expensetracker.repository.UserRepository;
import com.expensetracker.service.UserService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public AppUser saveUser(AppUser user) {
        return userRepository.save(user);
    }

    @Override
    public AppUser findByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }

    @Override
    public Optional<AppUser> findById(Long userId) {
        System.out.println(userId);
        return userRepository.findById(userId);
    }
}
