package com.adarsh.question_service_micro.Service;

import com.adarsh.question_service_micro.Dao.QuestionDAO;
import com.adarsh.question_service_micro.Model.Question;
import com.adarsh.question_service_micro.Model.QuestionWrapper;
import com.adarsh.question_service_micro.Model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    private QuestionDAO questionDAO;

    public List<Question> getAllQuestions() {
        return questionDAO.findAll();
    }

    public List<Question> getQuestionsByCategory(String category) {
        return questionDAO.findByCategory(category);
    }

    public Question addQuestion(Question question) {
        return questionDAO.save(question);
    }

    public void deleteQuestion(Question question) {
        questionDAO.delete(question);
    }

    public Question updateQuestion(Question question) {
        return questionDAO.save(question);
    }

    public ResponseEntity<List<Integer>> getQuestionsForQuiz(String category, int numQ) {
        return new ResponseEntity<>( questionDAO.findRandomByCategory(category,numQ) , HttpStatus.OK );
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(List<Integer> questionIds) {
        List<Question> questions = new ArrayList<>();
        for( Integer id : questionIds ){
            questions.add( questionDAO.findById( id ).get() );
        }
        List<QuestionWrapper> wrappers = new ArrayList<>();
        for( Question q : questions ){
            QuestionWrapper wrapper = new QuestionWrapper(
                    q.getId(),q.getQuestionTitle(),
                    q.getOption1(),q.getOption2(),
                    q.getOption3(),q.getOption4()
            );
            wrappers.add(wrapper);
        }
        return new ResponseEntity<>(wrappers,HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(List<Response> responses) {
        int score = 0;
        for( Response response : responses ){
            if( response.getResponse().equals( questionDAO.findById(response.getId()).get().getRightAnswer() ) ){
                score++;
            }
        }
        return new ResponseEntity<>( score , HttpStatus.OK );
    }
}
