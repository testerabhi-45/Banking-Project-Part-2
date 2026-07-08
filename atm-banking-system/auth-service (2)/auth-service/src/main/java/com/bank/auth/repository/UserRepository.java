package com.bank.auth.repository;

import com.bank.auth.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // Custom query method to find a user by their unique username
    Optional<User> findByUsername(String username);
}