package com.quizsystem.securequiz.controller;

import com.quizsystem.securequiz.model.Question;
import com.quizsystem.securequiz.model.QuizAttempt;
import com.quizsystem.securequiz.model.User;

import com.quizsystem.securequiz.repository.QuestionRepository;
import com.quizsystem.securequiz.repository.QuizAttemptRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
public class QuizController {

    @Autowired
    QuestionRepository questionRepository;

    @Autowired
    QuizAttemptRepository quizAttemptRepository;



    // OPEN QUIZ PAGE

    @GetMapping("/quiz")
    public String quizPage(Model model) {

        List<Question> questions =
                questionRepository.findAll();

        model.addAttribute("questions", questions);

        return "quiz";
    }



    // SUBMIT QUIZ

    @PostMapping("/submitQuiz")
    public String submitQuiz(@RequestParam Map<String, String> answers,
                             Model model,
                             HttpSession session) {

        List<Question> questions =
                questionRepository.findAll();

        int score = 0;

        for(Question q : questions) {

            String selectedAnswer =
                    answers.get("question_" + q.getId());

            if(selectedAnswer != null &&
                    selectedAnswer.equals(q.getCorrectAnswer())) {

                score++;
            }
        }



        // GET LOGGED USER

        User user =
                (User) session.getAttribute("loggedUser");



        // SAVE ATTEMPT

        QuizAttempt attempt =
                new QuizAttempt();

        attempt.setStudentName(user.getName());

        attempt.setScore(score);

        attempt.setTotalQuestions(questions.size());

        quizAttemptRepository.save(attempt);



        // SEND RESULT TO PAGE

        model.addAttribute("score", score);

        model.addAttribute("total", questions.size());

        return "result";
    }
}