package com.quiz.Controller;

import com.quiz.Entities.QuizEntity;
import com.quiz.Services.QuizServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    @Autowired
    private QuizServiceImpl quizService;

    public QuizController(QuizServiceImpl quizService) {
        this.quizService = quizService;
    }

    @PostMapping("/add")
    public ResponseEntity<QuizEntity> addQuiz(@RequestBody QuizEntity quiz)
    {
        return ResponseEntity.ok(quizService.addQuiz(quiz));
    }

    @GetMapping("/getQuiz")
    public ResponseEntity<List<QuizEntity>> getAllQuiz(){
        try {
            return ResponseEntity.ok(quizService.getAllQuiz());
        }
        catch (RuntimeException e){
                return  ResponseEntity.noContent().build();
        }
    }

    @GetMapping("/getQuiz/{id}")
    public ResponseEntity<QuizEntity> getQuiz(@PathVariable Long id){
        try {
            return ResponseEntity.ok(quizService.getQuiz(id));
        }
        catch (RuntimeException e){
            return  ResponseEntity.noContent().build();
        }
    }
}
