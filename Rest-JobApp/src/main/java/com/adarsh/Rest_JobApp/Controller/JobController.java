package com.adarsh.Rest_JobApp.Controller;

import com.adarsh.Rest_JobApp.model.JobPost;
import com.adarsh.Rest_JobApp.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class JobController {
    
    @Autowired
    private JobService service;
    
    @GetMapping(path="jobs",produces = {"application/json","application/xml"})
    public List<JobPost> getAllJobs(){
        return service.getAllJobs();
    }

    @GetMapping("job/{postId}")
    public JobPost getJob(@PathVariable("postId") int postId){
        return service.getJob( postId );
    }

    @PostMapping(path="job" ) //, consumes = {"application/xml"}
    public void addJob(@RequestBody JobPost jobPost ){
        service.addJob(jobPost);
    }

    @PutMapping("job")
    public JobPost updateJob(@RequestBody JobPost jobPost ){
        service.updateJob( jobPost );
        return service.getJob(jobPost.getPostId());
    }
    @DeleteMapping("job/{postId}")
    public String deleteJob( @PathVariable("postId") int postId ){
        service.deleteJob(postId);
        return "deleted";
    }
}
