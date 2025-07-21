package com.yashoda.adarsh.api_gateway_micro;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ApiGatewayMicroApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiGatewayMicroApplication.class, args);
	}

}
