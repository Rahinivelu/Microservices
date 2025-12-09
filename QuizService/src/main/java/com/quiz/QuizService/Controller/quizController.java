package com.quiz.QuizService.Controller;


import com.quiz.QuizService.Entities.quizEntity;
import com.quiz.QuizService.Service.quizService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class quizController {
    private quizService quizSer;
    
    public quizController (quizService quizSer) {
        this.quizSer = quizSer;
    }
    
    
    @PostMapping
    public quizEntity create(@RequestBody quizEntity quizentity){
        return quizSer.add (quizentity);
    }
    
    @GetMapping
    public List<quizEntity> get(){
        return quizSer.get ();
    }
    
    
    @GetMapping("/{id}")
    public quizEntity getOne(@PathVariable Long id) {
        return quizSer.get (id);
    }
}
