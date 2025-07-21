package com.adarsh.SpringBoot.model;

import org.springframework.stereotype.Component;

@Component
public class Laptop implements Computer {
    public void compile(){
        System.out.println("Compiling... using the Laptop");
    }
}
