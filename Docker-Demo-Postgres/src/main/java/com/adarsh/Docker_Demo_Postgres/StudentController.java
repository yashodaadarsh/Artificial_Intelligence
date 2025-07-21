package com.adarsh.Docker_Demo_Postgres;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    private StudentRepo repo;

    @GetMapping("/getAll")
    public List<Student> getAll(){
        return repo.findAll();
    }
}
