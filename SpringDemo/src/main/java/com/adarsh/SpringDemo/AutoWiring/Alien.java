package com.adarsh.SpringDemo.AutoWiring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component // Now it is sping responsibility to manage this object
public class Alien {

    @Autowired // this will create link between the two objects . Now spring is able to manage the object
            // Creating wire between two object ( Alien and Laptop )
    Laptop laptop;
    public void code(){
        laptop.compile();
        System.out.println("Coding...");
    }
}
