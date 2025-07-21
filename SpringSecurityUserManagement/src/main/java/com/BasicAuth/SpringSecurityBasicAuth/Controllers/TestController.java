package com.BasicAuth.SpringSecurityBasicAuth.Controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("test")
public class TestController {

    @GetMapping("/hello")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public String hello(){
        return "hello";
    }

    @PostMapping("/hello")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public String post(){
        return "Posted Sucessfully";
    }

    @DeleteMapping("hello")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public String delete(){
        return "Deleted Sucessfully";
    }

}
