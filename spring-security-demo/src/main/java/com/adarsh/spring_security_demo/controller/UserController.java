package com.adarsh.spring_security_demo.controller;

import com.adarsh.spring_security_demo.model.User;
import com.adarsh.spring_security_demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public User register( @RequestBody User user ){
        return service.save(user);
    }

}
