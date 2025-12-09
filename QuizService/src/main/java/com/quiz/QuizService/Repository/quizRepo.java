package com.quiz.QuizService.Repository;

import com.quiz.QuizService.Entities.quizEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface quizRepo extends JpaRepository<quizEntity,Long> {

}
