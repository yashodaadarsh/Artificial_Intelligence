package org.adarsh;

public class Laptop implements Computer {
    @Override
    public void compile(){
        System.out.println("Compiling... using the laptop.");
    }
}
