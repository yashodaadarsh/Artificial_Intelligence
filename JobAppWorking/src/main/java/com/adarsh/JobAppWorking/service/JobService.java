package com.adarsh.JobAppWorking.service;

import com.adarsh.JobAppWorking.model.JobPost;
import com.adarsh.JobAppWorking.repo.JobRepoJDBC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepoJDBC repo;
    public void addJob(JobPost job){
        repo.save(job);
    }

    public List<JobPost> getAllJobs( ){
        return repo.getAllPosts();
    }

}
