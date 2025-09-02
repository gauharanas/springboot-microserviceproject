package com.question.Controller;

import com.question.Entity.Question;
import com.question.QuestionServiceApplication;
import com.question.Service.QuestionServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

    @Autowired
    private QuestionServiceImpl questionService;

    public QuestionController(QuestionServiceImpl questionService) {
        this.questionService = questionService;
    }

    @PostMapping("/create")
    public ResponseEntity<Question> createQuestion(@RequestBody  Question question){
        return ResponseEntity.ok(questionService.addQuestion(question));
    }

    @GetMapping()
    public ResponseEntity<List<Question>> getAllQuestion(){
        return ResponseEntity.ok(questionService.getAllQuestion());
    }

    @GetMapping("/{id}")
    public  ResponseEntity<Question> getQuestion(@PathVariable Long id){
        return ResponseEntity.ok(questionService.getQuestion(id));
    }

    @GetMapping("/quiz/{quizId}")
    public ResponseEntity<List<Question>> getQuizQuestion(@PathVariable Long quizId){
        return ResponseEntity.ok(questionService.getQuestionOfQuiz(quizId));
    }
}
