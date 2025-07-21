package org.adarsh;


public class Alien {

    private int age;
    private int salary;
    private Computer com;

    // when we use the name atrribute we need to use this annotation when we not want to follow proper sequence
//    @ConstructorProperties({"laptop","age"})
    public Alien(Computer com, int age) {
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
