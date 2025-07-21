package com.adarsh.JobAppWorking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class JobAppWorkingApplication {

	public static void main(String[] args) {
		SpringApplication.run(JobAppWorkingApplication.class, args);
		System.out.println("Hello world");
	}

}
