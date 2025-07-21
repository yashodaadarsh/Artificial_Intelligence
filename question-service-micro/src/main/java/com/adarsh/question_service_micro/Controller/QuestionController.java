package com.adarsh.question_service_micro.Controller;

import com.adarsh.question_service_micro.Model.Question;
import com.adarsh.question_service_micro.Model.QuestionWrapper;
import com.adarsh.question_service_micro.Model.Response;
import com.adarsh.question_service_micro.Service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {

    @Autowired
    private QuestionService questionService;
    @Autowired
    Environment environment;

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

    // To make quiz service and questiion-service independent we need to do this

    //generateQuiz

    @GetMapping("generate")
    public ResponseEntity<List<Integer>> generateQuestionsForQuiz(@RequestParam String category , @RequestParam int numQ ){
        return questionService.getQuestionsForQuiz( category , numQ );
    }

    //getQuiestions for quiz

    @PostMapping("getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(@RequestBody List<Integer> questionIds ){
        System.out.println(environment.getProperty("local.server.port"));
        return questionService.getQuestionsFromId(questionIds);
    }

    //getScore
    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses ){
        return questionService.getScore( responses );
    }


}
