package com.quiz.quizdb.repository;

import com.quiz.quizdb.entity.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizRepository extends JpaRepository<Quiz, Long> {
}
