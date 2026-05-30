package com.example.payflow.controller;

import com.example.payflow.entity.User;
import com.example.payflow.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // 1. Register a new user with @RequestBody
    @PostMapping
    public ResponseEntity<User> registerUser(@RequestBody User user) {
        System.out.println("User received WITH @RequestBody: " + user);
        User savedUser = userService.registerUser(user);
        return ResponseEntity.ok(savedUser);
    }

    // Demonstration endpoint: Register WITHOUT @RequestBody
    @PostMapping("/no-body")
    public ResponseEntity<User> registerUserWithoutBody(User user) {
        System.out.println("User received WITHOUT @RequestBody: " + user);
        // We do not save this, just return it back to show what it looks like (fields should be null)
        return ResponseEntity.ok(user);
    }

    // 2. Return all registered users
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    // 3. Return a single user by their ID
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return userService.getUserById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Task 6: Look up a user by UPI ID
    @GetMapping("/upi/{upiId}")
    public ResponseEntity<User> getUserByUpiId(@PathVariable String upiId) {
        return userService.findByUpiId(upiId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Task 6: Find all users with a balance above a given amount (JPQL query)
    @GetMapping("/balance-above")
    public ResponseEntity<List<User>> getUsersWithBalanceAbove(@RequestParam Double amount) {
        List<User> users = userService.getUsersWithBalanceAbove(amount);
        return ResponseEntity.ok(users);
    }
}
