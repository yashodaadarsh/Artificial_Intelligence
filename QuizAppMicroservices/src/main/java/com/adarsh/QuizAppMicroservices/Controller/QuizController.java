package com.adarsh.QuizAppMicroservices.Controller;

import com.adarsh.QuizAppMicroservices.Model.Response;
import com.adarsh.QuizAppMicroservices.Service.QuizService;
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
    public ResponseEntity<?> createQuiz(@RequestParam String category , @RequestParam int numQ , @RequestParam String title ){
        return quizService.createQuiz(category , numQ , title);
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
