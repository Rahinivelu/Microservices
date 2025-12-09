package com.QuestionService.Service;

import com.QuestionService.Entity.Question;

import java.util.List;

public interface QuestionServ {
    
    Question create(Question question);
    
    List<Question> getAll();
    
    Question getOne(Long id);
    
    List<Question> getQuestionFromQuizId(Long id);
}
