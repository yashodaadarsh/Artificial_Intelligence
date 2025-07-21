package com.adarsh.Rest_JobApp.Controller;

import com.adarsh.Rest_JobApp.model.User;
import com.adarsh.Rest_JobApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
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
