package com.adarsh.spring_security_demo.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("hello")
    public String hello(HttpServletRequest request){
        return "hello " + request.getSession().getId();
    }

    @GetMapping("about")
    public String about( HttpServletRequest request ){
        return "about page " + request.getSession().getId();
    }
}
