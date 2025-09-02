package com.quiz.Services;

import com.quiz.Entities.QuizEntity;
import com.quiz.Repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuizServiceImpl implements QuizService {

    @Autowired
   private QuizRepository quizRepository;

    @Autowired
    private QuestionClient questionClient;

    public QuizServiceImpl(QuizRepository quizRepository, QuestionClient questionClient) {
        this.quizRepository = quizRepository;
        this.questionClient = questionClient;
    }

    @Override
    public QuizEntity addQuiz(QuizEntity quiz) {
        return quizRepository.save(quiz);
    }

    @Override
    public List<QuizEntity> getAllQuiz() {
        List<QuizEntity> quizzes = quizRepository.findAll();

        List<QuizEntity> quizList=  quizzes.stream().map(quiz -> {
            quiz.setQuestions(questionClient.getQuestionOfQuiz(quiz.getId()));
            return quiz;
        } ).collect(Collectors.toList());

        return quizList;
    }

    @Override
    public QuizEntity getQuiz(Long id) {
        QuizEntity quiz = quizRepository.findById(id).orElseThrow(()-> new RuntimeException("No Quiz Found!!"));
        quiz.setQuestions(questionClient.getQuestionOfQuiz(quiz.getId()));

        return quiz;

    }


}
