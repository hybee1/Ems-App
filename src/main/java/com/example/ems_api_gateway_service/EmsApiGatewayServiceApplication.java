package com.example.ems_api_gateway_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class EmsApiGatewayServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmsApiGatewayServiceApplication.class, args);
	}

}
