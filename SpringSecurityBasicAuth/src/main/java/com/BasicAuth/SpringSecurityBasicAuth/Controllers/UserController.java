package com.BasicAuth.SpringSecurityBasicAuth.Controllers;

import com.BasicAuth.SpringSecurityBasicAuth.Models.User;
import com.BasicAuth.SpringSecurityBasicAuth.Service.CustomUserDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
public class UserController {

    @Autowired
    private CustomUserDetailService service;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        try {
            System.out.println("Entered");
            User savedUser = service.save(user);
            System.out.println("In user controller " + savedUser);
            return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
        }
        catch (Exception e) {
            return new ResponseEntity<>("User Registration failed", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
