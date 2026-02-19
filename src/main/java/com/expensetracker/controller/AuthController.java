package com.expensetracker.controller;

import com.expensetracker.dto.AppUserDTO;
import com.expensetracker.dto.AuthDTO;
import com.expensetracker.model.AppUser;
import com.expensetracker.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody AppUserDTO appUserDTO){
        System.out.println("Username " + appUserDTO.getUsername());
        if(userService.findByUsername(appUserDTO.getUsername()) != null) {
            return ResponseEntity.badRequest().body("Username is already taken");
        } else {
            AppUser newUser = new AppUser();
            newUser.setFullName(appUserDTO.getFullName());
            newUser.setUsername(appUserDTO.getUsername());
            newUser.setPassword(passwordEncoder.encode(appUserDTO.getPassword()));
            userService.saveUser(newUser);
            return ResponseEntity.ok("User " + appUserDTO.getUsername() + " registered successfully");
        }

    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody AuthDTO authDTO) {

        return ResponseEntity.ok(
                authDTO.getUsername() + " has logged in successfully (implementation pending)");
    }
}
