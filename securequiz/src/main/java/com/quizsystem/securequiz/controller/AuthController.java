package com.quizsystem.securequiz.controller;

import com.quizsystem.securequiz.model.User;
import com.quizsystem.securequiz.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    UserRepository userRepository;


    @GetMapping("/")
    public String home() {
        return "login";
    }

    @GetMapping("/signup")
    public String signupPage(Model model) {

        model.addAttribute("user", new User());

        return "signup";
    }

    @PostMapping("/signup")
    public String signup(@ModelAttribute User user) {

        user.setPassword(user.getPassword());

        if(user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("STUDENT");
        }

        userRepository.save(user);

        return "redirect:/";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {

        User user = userRepository.findByEmail(email);

        if(user != null &&
                password.equals(user.getPassword())) {

            session.setAttribute("loggedUser", user);

            if(user.getRole().equals("ADMIN")) {
                return "redirect:/admin-dashboard";
            }

            return "redirect:/student-dashboard";
        }

        model.addAttribute("error", "Invalid Email or Password");

        return "login";
    }
    @GetMapping("/student-dashboard")
    public String studentDashboard() {

        return "student-dashboard";
    }
    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/";
    }
}