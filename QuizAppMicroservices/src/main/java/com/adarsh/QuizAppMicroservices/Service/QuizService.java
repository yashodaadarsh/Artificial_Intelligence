package com.adarsh.QuizAppMicroservices.Service;

import com.adarsh.QuizAppMicroservices.Dao.QuestionDAO;
import com.adarsh.QuizAppMicroservices.Dao.QuizDAO;
import com.adarsh.QuizAppMicroservices.Model.Response;
import com.adarsh.QuizAppMicroservices.Model.Question;
import com.adarsh.QuizAppMicroservices.Model.QuestionWrapper;
import com.adarsh.QuizAppMicroservices.Model.Quiz;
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
    private QuestionDAO questionDAO;


    public ResponseEntity<?> createQuiz(String category, int numQ, String title) {
        List<Question> questions = questionDAO.findRandomByCategory(category,numQ);
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);
        try{
            quizDAO.save(quiz);
        } catch (Exception e) {
            return new ResponseEntity<>("Failed to create Quiz", HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(quiz,HttpStatus.CREATED);
    }

    public ResponseEntity<?> getQuiz(int id) {
        Optional<Quiz> quiz = quizDAO.findById(id);
        List<QuestionWrapper> questions = new ArrayList<>();
        for( Question q : quiz.get().getQuestions() ){
            questions.add( new QuestionWrapper(q.getId() , q.getQuestionTitle() , q.getOption1() , q.getOption2() , q.getOption3() , q.getOption4() ) );
        }
        return new ResponseEntity<>(questions,HttpStatus.OK);
    }

    public ResponseEntity<Integer> calculateScore(int id, List<Response> response) {
        Optional<Quiz> quiz = quizDAO.findById(id);
        if( !quiz.isPresent() ){
            return new ResponseEntity<>(0,HttpStatus.BAD_REQUEST);
        }
        int i = 0 , score = 0;
        List<Question> questions = quiz.get().getQuestions();
        for( Question q : questions ){
            if( q.getRightAnswer().equals( response.get(i).getResponse() ) )
                score++;
            i++;
        }
        return new ResponseEntity<>(score,HttpStatus.OK);
    }
}
