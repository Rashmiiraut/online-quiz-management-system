package com.quizsystem.securequiz.controller;

import com.quizsystem.securequiz.model.Question;
import com.quizsystem.securequiz.repository.QuestionRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class AdminController {

    @Autowired
    QuestionRepository questionRepository;



    // OPEN ADMIN DASHBOARD

    @GetMapping("/admin-dashboard")
    public String adminDashboard(Model model) {

        List<Question> questions =
                questionRepository.findAll();

        model.addAttribute("questions", questions);

        return "admin-dashboard";
    }



    // ADD QUESTION

    @PostMapping("/add-question")
    public String addQuestion(@ModelAttribute Question question) {

        questionRepository.save(question);

        return "redirect:/admin-dashboard";
    }



    // DELETE QUESTION

    @GetMapping("/delete-question/{id}")
    public String deleteQuestion(@PathVariable int id) {

        questionRepository.deleteById(id);

        return "redirect:/admin-dashboard";
    }
}