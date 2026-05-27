package com.quizsystem.securequiz.repository;

import com.quizsystem.securequiz.model.Question;

import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepository
        extends JpaRepository<Question, Integer> {
}