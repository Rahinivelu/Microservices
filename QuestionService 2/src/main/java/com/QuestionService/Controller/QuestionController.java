package com.QuestionService.Controller;


import com.QuestionService.Entity.Question;
import com.QuestionService.Service.QuestionServ;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {
    
    private QuestionServ questionServ;
    
    public QuestionController (QuestionServ questionServ) {
        this.questionServ = questionServ;
    }
    
    @PostMapping
    public Question add(@RequestBody Question question){
        return questionServ.create (question);
    }
    
    @GetMapping
    public List<Question> getAll(){
        return questionServ.getAll ();
    }
    
    @GetMapping("/{id}")
    public Question getOne(@PathVariable Long id){
        return questionServ.getOne (id);
    }
    
    @GetMapping("/quiz/{quizId}")
    public List<Question> getAlltheQuestionFromQuiz(@PathVariable Long quizId){
        return questionServ.getQuestionFromQuizId (quizId);
    }
}
