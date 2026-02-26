package com.microservice1_1.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import com.microservice1_1.dto.User;


 

//in order to get user details developing this class 
@FeignClient(name = "AUTHSERVICE") // add FeignClient dependency, 
//AUTHSERVICE same as registered with eurekaserver
public interface AuthServiceFeignClient {
	// feign client will call this method which i developed in authservice authController
		// @GetMapping getusersByUserName
		// & than i will use this signature ( public User getusersByUserName(@RequestParam String username) {)
	 
    @GetMapping("/api/v1/auth/get-user") // we have to call this 
    User findByUsername(@RequestParam("username") String username, @RequestHeader("Authorization") String token);
   
    // when we fetch user details i require 'DTO' to hold this user information
    // that's coming from different DB(authService).
}
//In Feign client url we are supplying 2 thing 'findByUsername' & token so it will interact with
// authservice url from there it will get user details obj.
