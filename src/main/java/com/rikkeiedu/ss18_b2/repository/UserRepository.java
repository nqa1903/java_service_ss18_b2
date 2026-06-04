package com.rikkeiedu.ss18_b2.repository;

import com.rikkeiedu.ss18_b2.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository
        extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
}