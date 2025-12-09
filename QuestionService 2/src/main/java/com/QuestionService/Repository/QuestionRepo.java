package com.QuestionService.Repository;

import com.QuestionService.Entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public interface QuestionRepo extends JpaRepository<Question, Long> {
    
    
    List<Question> findByQuizId(Long quizId);
}
