package com.microservice1_1;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.web.bind.annotation.GetMapping;
 
// microservice1_1 will talk with auth_service with this url @GetMapping("/api/v1/auth/get-user")

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class Microservice11Application {

	public static void main(String[] args) {
		SpringApplication.run(Microservice11Application.class, args);
	}

}
