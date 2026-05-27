package com.quizsystem.securequiz.repository;

import com.quizsystem.securequiz.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {

    User findByEmail(String email);
}