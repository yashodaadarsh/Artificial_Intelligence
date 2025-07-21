package com.adarsh.quiz_service_microservice.Service;


import com.adarsh.quiz_service_microservice.Dao.QuizDAO;
import com.adarsh.quiz_service_microservice.Feign.QuizInterface;
import com.adarsh.quiz_service_microservice.Model.Question;
import com.adarsh.quiz_service_microservice.Model.QuestionWrapper;
import com.adarsh.quiz_service_microservice.Model.Quiz;
import com.adarsh.quiz_service_microservice.Model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    private QuizDAO quizDAO;
    @Autowired
    private QuizInterface quizInterface;


    public ResponseEntity<?> createQuiz(String category, int numQ, String title) {
          List<Integer> questions = quizInterface.generateQuestionsForQuiz(category,numQ).getBody();
          Quiz quiz = new Quiz();
          quiz.setTitle(title);
          quiz.setQuestions(questions);
          Quiz savedQuiz = quizDAO.save(quiz);
          return new ResponseEntity<>(savedQuiz,HttpStatus.CREATED);
    }

    public ResponseEntity<?> getQuiz(int id) {
        Optional<Quiz> quiz = quizDAO.findById(id);
        List<Integer> questionids = quiz.get().getQuestions();
        List<QuestionWrapper> questions = quizInterface.getQuestionsFromId(questionids).getBody();
        return new ResponseEntity<>(questions,HttpStatus.OK);
    }

    public ResponseEntity<Integer> calculateScore(int id, List<Response> response) {
        Optional<Quiz> quiz = quizDAO.findById(id);
        int score = quizInterface.getScore(response).getBody();
        return new ResponseEntity<>(score,HttpStatus.OK);
    }
}
