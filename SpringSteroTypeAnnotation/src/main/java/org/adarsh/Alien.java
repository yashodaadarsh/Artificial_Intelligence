package org.adarsh;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Alien {

    @Value("21")
    private int age;
    private int salary;
//    @Autowired for field injection
    private Computer com;

    // when we use the name atrribute we need to use this annotation when we not want to follow proper sequence
    //@ConstructorProperties({"laptop","age"})
    public Alien(@Autowired Computer com, int age) { // for constructin injection
        this.com = com;
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public Computer getCom() {
        return com;
    }

    @Autowired // for setter injection
    @Qualifier("laptop") // name is the name of class with small letters
    public void setCom(Computer com) {
        this.com = com;
    }

    public Alien() {
        System.out.println("Alien object created");
    }

    public void code(){
        com.compile();
        System.out.println("Coding...");
    }

}
