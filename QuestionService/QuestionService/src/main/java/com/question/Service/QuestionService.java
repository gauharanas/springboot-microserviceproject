package com.question.Service;

import com.question.Entity.Question;

import java.util.List;

public interface QuestionService {

    Question addQuestion(Question q);

    List<Question> getAllQuestion();

    Question getQuestion(Long id);

    List<Question> getQuestionOfQuiz(Long quizId);
}
