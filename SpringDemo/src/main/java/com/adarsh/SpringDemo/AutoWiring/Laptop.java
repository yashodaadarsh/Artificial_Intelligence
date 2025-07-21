package com.adarsh.SpringDemo.AutoWiring;

import org.springframework.stereotype.Component;

@Component
public class Laptop {
    public void compile(){
        System.out.println("Compiling...");
    }
}
