package com.microservice1_1.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.microservice1_1.client.AuthServiceFeignClient;
import com.microservice1_1.dto.User;

import java.io.IOException;
import java.util.Collections;

// filter package is required 
// my api-gateway localhost:5555/micro1/message to this i am submitting JwtToken that will be validated
// by api-gateway after validating that token will automatically come to backend in filter class
// now , in filter class from that token extracting the details

//this is same class which we developed in authservice
//when i enter my API-Gateway url with the token , API-Gateway will validate the 
//token if valid than that token will reach here 'doFilterInternal' method inside request obj
//from that token i am going to extract the username
//taking that username i have to use authservice(authServiceFeignClient.findByUsername) databse
// get the userdetails.
 // to get the userdetails i am using feign client ( User findByUsername which will interact with db & will User obj  ) in AuthServiceFeignClient class
// i am getting user obj that i will set in UsernamePasswordAuthenticationToken & SecurityContextHolder.



@Component // @Service
public class JwtFilter extends OncePerRequestFilter { //JwtFilter has to extend OncePerRequestFilter
	@Autowired
    private JwtService jwtService; //JwtFilter use JwtService bcoz JwtService require validate token & retrieve the username
    
    @Autowired
    private AuthServiceFeignClient authServiceFeignClient;
	    	
	    @Override
	   
	    protected void doFilterInternal(HttpServletRequest request, //step1. Jwt Filter takes the url'request' from jwtService 
	                                    HttpServletResponse response,
	                                    FilterChain filterChain) throws ServletException, IOException {
			// TODO Auto-generated method stub
	    	String authHeader = request.getHeader("Authorization");// inside header there is a key called Authorization, which will give me value(TOKEN) which is storing in authHeader
		      	
  	if (authHeader != null && authHeader.startsWith("Bearer ")) {
  		String jwt = authHeader.substring(7);  
  		String username = jwtService.validateTokenAndRetrieveSubject(jwt);  // taking token & validating i.e., extracting the username
// step 2 .JwtFilter takes the url & from url taking token & validating token 
  		
  		User user = authServiceFeignClient.findByUsername(username,authHeader); // the username we got in step2 giving it to feign client
          // step3
  		//using authServiceFeignClient findByUsername to thai iam supplying username & authHeader(token) ,supplying token bcoz that url in my authservice is secured one
  		
  		//FeignClient will interact with authService 
  		//authService will get the userdetails that details storing user obj
         
         //step4 user details putting that into UsernamePasswordAuthenticationToken & storing in authToken
         var authToken = new UsernamePasswordAuthenticationToken(
         		user, null, Collections.singleton(new SimpleGrantedAuthority(user.getRole())));

         authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
         SecurityContextHolder.getContext().setAuthentication(authToken);
     }// step5 once user details is set into authToken &  SecurityContextHolder
  	// permission is taken from spring security to process this url.


 filterChain.doFilter(request, response);


}
}