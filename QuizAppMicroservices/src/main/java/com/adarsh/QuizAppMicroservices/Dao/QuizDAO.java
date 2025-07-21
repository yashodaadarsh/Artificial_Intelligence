package com.adarsh.QuizAppMicroservices.Dao;

import com.adarsh.QuizAppMicroservices.Model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizDAO extends JpaRepository<Quiz, Integer> {
}
