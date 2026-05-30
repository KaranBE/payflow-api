package com.example.payflow.service;

import com.example.payflow.entity.User;
import com.example.payflow.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    /*
     * @Autowired:
     * 
     * What Spring is doing at startup:
     * 1. Component Scanning: Spring scans the package tree (starting from @SpringBootApplication class)
     *    and identifies classes annotated with stereotype annotations like @Service, @Repository, etc.
     * 2. Proxy Generation & Bean Registration: For interfaces extending JpaRepository (like UserRepository),
     *    Spring Data JPA dynamically creates a JDK dynamic proxy class that implements UserRepository,
     *    containing all database operation logic, and registers it as a Bean in the Spring Application Context.
     * 3. Dependency Injection (DI): Spring instantiates the UserService bean. It discovers the @Autowired
     *    annotation on the userRepository field, looks up the registered UserRepository proxy bean in the
     *    Application Context, and injects (wires) it into this field automatically.
     */
    @Autowired
    private UserRepository userRepository;

    public User registerUser(User user) {
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public Optional<User> findByUpiId(String upiId) {
        return userRepository.findByUpiId(upiId);
    }

    // Task 6: Custom query invocation
    public List<User> getUsersWithBalanceAbove(Double amount) {
        return userRepository.findUsersWithBalanceGreaterThan(amount);
    }
}
