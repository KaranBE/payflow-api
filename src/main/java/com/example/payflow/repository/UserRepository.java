package com.example.payflow.repository;

import com.example.payflow.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Task 3: Derived query method to find a user by their UPI ID
    Optional<User> findByUpiId(String upiId);

    // Task 6: Custom query using JPQL (Java Persistence Query Language)
    // Selects users whose wallet balance is strictly greater than the given amount.
    @Query("SELECT u FROM User u WHERE u.balance > :balanceThreshold")
    List<User> findUsersWithBalanceGreaterThan(@Param("balanceThreshold") Double balanceThreshold);
}
