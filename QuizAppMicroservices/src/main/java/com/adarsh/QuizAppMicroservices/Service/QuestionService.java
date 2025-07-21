package com.adarsh.QuizAppMicroservices.Service;

import com.adarsh.QuizAppMicroservices.Dao.QuestionDAO;
import com.adarsh.QuizAppMicroservices.Model.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
}
