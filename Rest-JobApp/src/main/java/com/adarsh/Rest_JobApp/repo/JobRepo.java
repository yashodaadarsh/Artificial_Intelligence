package com.adarsh.Rest_JobApp.repo;

import com.adarsh.Rest_JobApp.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public interface JobRepo extends JpaRepository<JobPost,Integer> {
//    private List<JobPost> jobs = new ArrayList<>( Arrays.asList(
//            new JobPost(
//                    1,
//                    "Software Engineer",
//                    "Responsible for developing REST APIs and working on backend logic.",
//                    2,
//                    Arrays.asList("Java", "Spring Boot", "MySQL", "Docker")
//            ),
//            new JobPost(
//                    2,
//                    "Frontend Developer",
//                    "Create responsive UI components and integrate with REST APIs.",
//                    1,
//                    Arrays.asList("React", "JavaScript", "HTML", "CSS")
//            ),
//            new JobPost(
//                    3,
//                    "Data Analyst",
//                    "Analyze data trends and create reports using BI tools.",
//                    3,
//                    Arrays.asList("Python", "Pandas", "SQL", "Power BI")
//            ),
//            new JobPost(
//                    4,
//                    "DevOps Engineer",
//                    "Manage CI/CD pipelines and monitor system health.",
//                    4,
//                    Arrays.asList("Jenkins", "AWS", "Kubernetes", "Bash")
//            )
//        )
//    );
//    public List<JobPost> getAllJobs() {
//        return jobs;
//    }
//
//    public void addJob(JobPost job) {
//        jobs.add(job);
//        System.out.println(job);
//    }
//
//    public JobPost getJob(int postId) {
//
//        for( JobPost job : jobs ){
//            if( job.getPostId() == postId ){
//                return job;
//            }
//        }
//
//        return null;
//    }
//
//    public void updateJob(JobPost jobPost) {
//        for( JobPost post : jobs ){
//            if( post.getPostId() == jobPost.getPostId() ){
//                post.setPostProfile(jobPost.getPostProfile());
//                post.setPostDesc( jobPost.getPostDesc() );
//                post.setReqExperience( jobPost.getReqExperience() );
//                post.setPostTechStack( jobPost.getPostTechStack() );
//                break;
//            }
//        }
//    }
//
//    public void deleteJob(int postId) {
//        for( JobPost job : jobs ){
//            if( job.getPostId() == postId ){
//                jobs.remove(job);
//                break;
//            }
//        }
//    }
}
