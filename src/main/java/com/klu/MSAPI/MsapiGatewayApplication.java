package com.klu.MSAPI;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MsapiGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsapiGatewayApplication.class, args);
		System.out.println("API Gateway running on port 8080");
	}

}
