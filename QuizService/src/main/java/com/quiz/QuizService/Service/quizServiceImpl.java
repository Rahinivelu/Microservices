package com.quiz.QuizService.Service;

import com.quiz.QuizService.Entities.quizEntity;
import com.quiz.QuizService.FeignClient.QuestionClient;
import com.quiz.QuizService.Repository.quizRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service
public class quizServiceImpl implements quizService {
   
    
    private quizRepo quizRepos;
    private QuestionClient questionClient;
    
    public quizServiceImpl (quizRepo quizRepos, QuestionClient questionClient) {
        this.quizRepos = quizRepos;
        this.questionClient = questionClient;
    }
    
    @Override
    public quizEntity add (quizEntity quiz) {
        return quizRepos.save(quiz);
    }
    
    @Override
    public List<quizEntity> get () {
        
        List<quizEntity> quizess=quizRepos.findAll ();
        List<quizEntity> newQuizess=quizess.stream ().map (
                quizEntity->{quizEntity.setQuestions (questionClient.getQuestionsOfQuiz (quizEntity.getId ()));
                return quizEntity;
                }).collect (Collectors.toList ());
        
        return newQuizess;
    }
    
    @Override
    public quizEntity get (Long id) {
        quizEntity  quiz=quizRepos.findById (id).orElseThrow (()-> new RuntimeException ("Quiz not found"));
        quiz.setQuestions (questionClient.getQuestionsOfQuiz (quiz.getId ()));
        return quiz;
    }
}
