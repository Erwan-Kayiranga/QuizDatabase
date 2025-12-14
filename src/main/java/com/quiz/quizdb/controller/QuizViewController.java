package com.quiz.quizdb.controller;

import com.quiz.quizdb.entity.Quiz;
import com.quiz.quizdb.entity.Question;
import com.quiz.quizdb.repository.QuizRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@Controller
public class QuizViewController {

    private final QuizRepository quizRepository;

    public QuizViewController(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    @GetMapping("/quizzes")
    public String showQuizzes(Model model) {
        System.out.println(">>> MVC controller reached");
        model.addAttribute("quizzes", quizRepository.findAll());
        return "quiz-list";
    }

    @GetMapping("/quizzes/{id}")
    public String takeQuiz(@PathVariable Long id, Model model) {
        Quiz quiz = quizRepository.findById(id).orElseThrow();
        model.addAttribute("quiz", quiz);
        return "take-quiz";
    }

    @PostMapping("/quizzes/{id}/submit")
    public String submitQuiz(
            @PathVariable Long id,
            @RequestParam Map<String, String> answers,
            Model model
    ) {
        Quiz quiz = quizRepository.findById(id).orElseThrow();

        int score = 0;
        for (Question question : quiz.getQuestions()) {
            String userAnswer = answers.get(String.valueOf(question.getId()));
            if (question.getCorrectAnswer().equalsIgnoreCase(userAnswer)) {
                score++;
            }
        }

        model.addAttribute("quiz", quiz);
        model.addAttribute("score", score);
        model.addAttribute("total", quiz.getQuestions().size());

        return "quiz-result";
    }



}
