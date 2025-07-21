package com.adarsh.SpringJDBC.service;

import com.adarsh.SpringJDBC.model.Student;
import com.adarsh.SpringJDBC.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepo repo;


    public void addStudent(Student student) {
        repo.save(student);
    }

    public StudentRepo getRepo() {
        return repo;
    }

    public void setRepo(StudentRepo repo) {
        this.repo = repo;
    }

    public List<Student> getAll() {
        return repo.findAll();
    }
}
