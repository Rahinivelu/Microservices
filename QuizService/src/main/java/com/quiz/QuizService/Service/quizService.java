package com.quiz.QuizService.Service;

import com.quiz.QuizService.Entities.quizEntity;
import java.util.*;

public interface quizService {
    
    quizEntity add(quizEntity quiz);
    
    List<quizEntity> get();
    
    quizEntity get(Long id);
    
   
}
