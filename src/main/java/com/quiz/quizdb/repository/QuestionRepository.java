package com.quiz.quizdb.repository;

import com.quiz.quizdb.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepository extends JpaRepository<Question, Long> {
}
