package com.quizsystem.securequiz.controller;

import com.quizsystem.securequiz.model.QuizAttempt;
import com.quizsystem.securequiz.repository.QuizAttemptRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class DashboardController {

    @Autowired
    QuizAttemptRepository quizAttemptRepository;



    @GetMapping("/leaderboard")
    public String leaderboard(Model model) {

        List<QuizAttempt> topScores =
                quizAttemptRepository
                        .findTop10ByOrderByScoreDesc();

        model.addAttribute("topScores", topScores);

        return "leaderboard";
    }
}