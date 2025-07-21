package com.adarsh.spring_data_rest.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Data // Lombok annotation. It will generate all getters, setters , toString & hashCode method all are handled by the lombok
@NoArgsConstructor // genereates noargs constructor
@AllArgsConstructor
@Component
@Entity
public class JobPost {

    @Id
    private int postId;

    private String postProfile;
    private String postDesc;
    private int reqExperience;

    private List<String> postTechStack;
}

