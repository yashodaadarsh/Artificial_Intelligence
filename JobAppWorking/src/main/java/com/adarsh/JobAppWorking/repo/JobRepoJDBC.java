package com.adarsh.JobAppWorking.repo;

import com.adarsh.JobAppWorking.model.JobPost;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class JobRepoJDBC {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void save(JobPost job) {
        entityManager.persist(job);
    }

    public List<JobPost> getAllPosts() {
        return entityManager.createQuery("from JobPost", JobPost.class).getResultList();
    }
}
