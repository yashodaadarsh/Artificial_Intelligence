package com.adarsh.QuizAppMicroservices.Controller;

import com.adarsh.QuizAppMicroservices.Model.Question;
import com.adarsh.QuizAppMicroservices.Service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @GetMapping("all")
    public List<Question> getQuestions(){
        return questionService.getAllQuestions();
    }

    @GetMapping("category/{category}")
    public List<Question> getQuestionsByCategory(@PathVariable String category ){
        return questionService.getQuestionsByCategory(category);
    }

    @PostMapping("add")
    public ResponseEntity<?> addQuestion( @RequestBody Question question ){
        try{
            Question savedQuestion = questionService.addQuestion(question);
            return new ResponseEntity<>( savedQuestion , HttpStatus.ACCEPTED );
        } catch (Exception e) {
            return new ResponseEntity<>( "Failed to Store the data" , HttpStatus.BAD_REQUEST );
        }
    }

    @PostMapping("update")
    public ResponseEntity<?> updateQuestion( @RequestBody Question question ){
        try{
            Question updatedQuestion = questionService.updateQuestion(question);
            return new ResponseEntity<>( updatedQuestion , HttpStatus.ACCEPTED );
        } catch (Exception e) {
            return new ResponseEntity<>( "Failed to update the data" , HttpStatus.BAD_REQUEST );
        }
    }

    @DeleteMapping("delete")
    public String deleteQuestion( @RequestBody Question question ){
        questionService.deleteQuestion(question);
        return "Deleted Sucessfully";
    }
}
