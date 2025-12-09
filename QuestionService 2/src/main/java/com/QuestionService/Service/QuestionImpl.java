package com.QuestionService.Service;

import com.QuestionService.Entity.Question;
import com.QuestionService.Repository.QuestionRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionImpl implements QuestionServ {
    
    private QuestionRepo questionRepo;
    
    public QuestionImpl (QuestionRepo questionRepo) {
        this.questionRepo = questionRepo;
    }
    
    @Override
    public Question create (Question question) {
        return questionRepo.save (question);
    }
    
    @Override
    public List<Question> getAll () {
        return questionRepo.findAll ();
    }
    
    @Override
    public Question getOne (Long id) {
        return questionRepo.findById (id).orElseThrow (()-> new RuntimeException ("Question not found"));
    }
    
    @Override
    public List<Question> getQuestionFromQuizId (Long id) {
        return questionRepo.findByQuizId (id);
    }
}
