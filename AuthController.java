package com.Security.controller;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Security.dto.LoginDto;
import com.Security.dto.UserDto;
import com.Security.entity.APIResponse;
import com.Security.entity.User;
import com.Security.jwt.JWTService;
import com.Security.repository.UserRepository;
import com.Security.service.AuthService;


@RestController
@RequestMapping("/api/v1/auth")
            //          http://localhost:8080/api/v1/auth/register                                                            

public class AuthController {
	
	@Autowired
	private AuthService authService;
	
	@Autowired
	private AuthenticationManager authManager;
	
	@Autowired
	private JWTService  jwtService ;
	
	@Autowired
	private UserRepository userReposoitory;
	
	
	 @PostMapping("/register")
	    public ResponseEntity<APIResponse<String>> register(@RequestBody UserDto dto) {
	        APIResponse<String> response = authService.register(dto);
	        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));
	    }
	 

	 @PostMapping("/login")
	  //       http://localhost:8080/swagger-ui/index.html#/
	  //         http://localhost:8080/api/v1/auth/login
	 
	 public ResponseEntity<APIResponse<String>> loginCheck(@RequestBody LoginDto loginDto){
		 APIResponse<String> response = new APIResponse<>();
		 
		 UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(loginDto.getUsername() , loginDto.getPassword());
		 
		 try {
			 Authentication authenticate = authManager.authenticate(token);
			 
			 if(authenticate.isAuthenticated()) {
				 
				 String jwtToken = jwtService.generateToken(loginDto.getUsername(),
			                authenticate.getAuthorities().iterator().next().getAuthority());

				 response.setMessage("Login Sucessful");
				 response.setStatus(200);
				 response.setData(jwtToken);
				 return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));
			 
			 }
			 
			
		 }catch(Exception e) {
			 e.printStackTrace();  
		 }
		
		 response.setMessage("Loging Failded");
		 response.setStatus(401);
		 response.setData("User Un-Authorized Access");
		 return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getStatus()));
	 }
	 
	 
	 @GetMapping("/get-user")
	 public User getUser(@RequestParam String username) {
		 return userReposoitory.findByUsername(username);
	 }
	 

}

