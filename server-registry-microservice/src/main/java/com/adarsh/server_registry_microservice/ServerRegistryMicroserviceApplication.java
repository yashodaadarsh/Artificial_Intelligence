package com.adarsh.server_registry_microservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class ServerRegistryMicroserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServerRegistryMicroserviceApplication.class, args);
	}

}
