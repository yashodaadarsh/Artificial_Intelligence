package com.adarsh.quiz_service_microservice.Controller;

import com.adarsh.quiz_service_microservice.Model.QuizDTO;
import com.adarsh.quiz_service_microservice.Model.Response;
import com.adarsh.quiz_service_microservice.Service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    private QuizService quizService;

    @PostMapping("/create")
    public ResponseEntity<?> createQuiz(@RequestBody QuizDTO quizdto ){
        return quizService.createQuiz(quizdto.getCategory(),quizdto.getNumQ(),quizdto.getTitle());
    }

    @GetMapping("get/{id}")
    public ResponseEntity<?> getQuiz( @PathVariable int id ){
        return quizService.getQuiz(id);
    }

    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> getScore(@PathVariable int id , @RequestBody List<Response> response ){
        return quizService.calculateScore(id,response);
    }

}
