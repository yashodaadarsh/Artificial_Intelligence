package com.adarsh.SpringDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringDemoApplication {

	public static void main(String[] args) {
//		SpringApplication.run(SpringDemoApplication.class, args);// It activates the spring framework
//		it also has a called container which is used to create beans( objects )
//		Any object which is created, managed by the spring is called beans

//		in jvm we have special area called container from where spring is able to create the ojects.
//		Spring basically create objects using the Application Context.


		ApplicationContext context = SpringApplication.run(SpringDemoApplication.class, args); // It returns the application context object. So we can use it
		// first we need to add the class to the IoC container
		// keep annotaion Component on the class. Saying that spring to manage this particular object


		//Spring is taken this object in the container and it is also getting injected when we call getBean().
		// This is dependency Injection
		Alien obj = context.getBean(Alien.class);
		obj.code();

		//are we getting two objects or same object reference. we will discuss it later
		Alien obj1 = context.getBean(Alien.class);
		obj1.code();

	}

}
