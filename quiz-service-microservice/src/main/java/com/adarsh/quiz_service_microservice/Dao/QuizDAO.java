package com.adarsh.quiz_service_microservice.Dao;

import com.adarsh.quiz_service_microservice.Model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizDAO extends JpaRepository<Quiz, Integer> {
}
