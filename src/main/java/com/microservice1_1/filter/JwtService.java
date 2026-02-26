package com.microservice1_1.filter;
//same class which we developed in authservice
 
import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

import java.util.Date;
@Service
 public class JwtService {

 
	 
private static final String SECRET_KEY = "my-super-secret-key"; // this is secret key that we want to apply on the token while generating
// THIS SECRET_KEY must match from JwtService of authService 
//common file b/w them config Class , JwtService & JwtFilter.
//JwtFilter take the url


private static final long EXPIRATION_TIME = 86400000; // Expiry time of the token

// to validate the token  so for this requires JwtToken dependency 
public String validateTokenAndRetrieveSubject(String token) {  
	    return JWT.require(Algorithm.HMAC256(SECRET_KEY))  
    		
    		 
    		.build() 
        .verify(token) 
        .getSubject();  
}}

