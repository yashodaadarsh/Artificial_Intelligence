package com.adarsh.SpringDemo;

import org.springframework.stereotype.Component;

@Component // Now it is sping responsibility to manage this object
public class Alien {
    public void code(){
        System.out.println("Coding...");
    }
}
