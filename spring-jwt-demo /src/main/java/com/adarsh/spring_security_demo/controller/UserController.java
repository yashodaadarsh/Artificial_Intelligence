package com.adarsh.spring_security_demo.controller;

import com.adarsh.spring_security_demo.model.User;
import com.adarsh.spring_security_demo.service.JWTService;
import com.adarsh.spring_security_demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    private UserService service;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JWTService jwtService;

    @PostMapping("/register")
    public User register( @RequestBody User user ){
        return service.save(user);
    }

    @PostMapping("login")
    public String login(@RequestBody User user){
        Authentication authentication = authenticationManager.authenticate(
          new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword())
        );
        try{
            if ( authentication.isAuthenticated() )
                return jwtService.getToken(user.getUsername());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return "Login Faliure";
    }

}
