package com.adarsh.SpringBoot.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component // Now it is sping responsibility to manage this object
public class Alien {
    private int age;


    private Computer com;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Computer getCom() {
        return com;
    }

    @Autowired
    @Qualifier("laptop")
    public void setCom( Computer com) {
        this.com = com;
    }

    public void code(){
        com.compile();
        System.out.println("Coding...");
    }
}
