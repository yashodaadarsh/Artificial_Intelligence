package com.adarsh.JobAppWorking.service;

import com.adarsh.JobAppWorking.model.JobPost;
import com.adarsh.JobAppWorking.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class JobService {



    @Autowired
    private JobRepo repo;
    public void addJob(JobPost job){
        repo.save(job);
    }

    public List<JobPost> getAllJobs( ){
        return repo.findAll();
    }

    public void load(){
        List<JobPost> jobs = new ArrayList<>( Arrays.asList(
                new JobPost(
                        1,
                        "Software Engineer",
                        "Responsible for developing REST APIs and working on backend logic.",
                        2,
                        Arrays.asList("Java", "Spring Boot", "MySQL", "Docker")
                ),
                new JobPost(
                        2,
                        "Frontend Developer",
                        "Create responsive UI components and integrate with REST APIs.",
                        1,
                        Arrays.asList("React", "JavaScript", "HTML", "CSS")
                ),
                new JobPost(
                        3,
                        "Data Analyst",
                        "Analyze data trends and create reports using BI tools.",
                        3,
                        Arrays.asList("Python", "Pandas", "SQL", "Power BI")
                ),
                new JobPost(
                        4,
                        "DevOps Engineer",
                        "Manage CI/CD pipelines and monitor system health.",
                        4,
                        Arrays.asList("Jenkins", "AWS", "Kubernetes", "Bash")
                )
        )
        );
        repo.saveAll(jobs);
    }

    public List<JobPost> search(String search) {
        return repo.findByPostProfileContainingOrPostDescContaining(search , search);
    }
}
