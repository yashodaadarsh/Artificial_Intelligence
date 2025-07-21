package com.adarsh.quiz_service_microservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class QuizServiceMicroserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(QuizServiceMicroserviceApplication.class, args);
	}

}
