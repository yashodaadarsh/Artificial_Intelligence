package com.adarsh.quiz_service_microservice.Model;

import lombok.Data;

@Data
public class QuizDTO {
    private String category;
    private int numQ;
    private String title;
}
