package com.BasicAuth.SpringSecurityBasicAuth.Controllers;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("test")
public class TestController {

    @GetMapping("/hello")
    public String hello(){
        return "hello";
    }

    @PostMapping("/hello")
    public String post(){
        return "Posted Sucessfully";
    }

    @DeleteMapping("hello")
    public String delete(){
        return "Deleted Sucessfully";
    }

}
