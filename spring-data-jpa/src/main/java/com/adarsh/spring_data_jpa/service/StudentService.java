package com.adarsh.spring_data_jpa.service;

import com.adarsh.spring_data_jpa.model.Student;
import com.adarsh.spring_data_jpa.repository.StudentRepo;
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

    public Student findById(int i) {
        return repo.findById(i).orElse(new Student());
    }

    public List<Student> findByName(String name) {
        return repo.findByName(name);
    }

    public List<Student> findByMarks(int i) {
        return repo.findByMarks(i);
    }
    

    public List<Student> findByMarksGreaterThanAndMarksLessThan(int i , int j) {
        return repo.findByMarksGreaterThanAndMarksLessThan(i , j);
    }

    public List<Student> findByMarksGreaterThan(int i) {
        return repo.findByMarksGreaterThan(i);
    }

    public void update(Student s3) {
        repo.save(s3);
    }

    public void delete(Student s){
        repo.delete(s);
    }
}
