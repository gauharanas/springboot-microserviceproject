package com.quiz.Services;

import com.quiz.Entities.QuizEntity;
import org.springframework.stereotype.Service;

import java.util.List;


public interface QuizService {

    QuizEntity addQuiz(QuizEntity quiz);

    List<QuizEntity> getAllQuiz();

    QuizEntity getQuiz(Long id);

}
