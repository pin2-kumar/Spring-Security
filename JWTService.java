package com.Security.jwt;

import java.util.Date;

import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

@Service

  // http://localhost:8080/api/v1/auth/login
public class JWTService {
	
 private static final long EXPIRATION_TIME = 86400000;
 private static final String SECRET_KEY = "secret12345"; //TIME only one day valid
 
 public String generateToken(String username, String role) {
	 
     return JWT.create()
         .withSubject(username)
         .withClaim("role", role)
         .withIssuedAt(new Date())
         .withExpiresAt(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
         .sign(Algorithm.HMAC256(SECRET_KEY));
 }
 
  public String validateTokenAndRetrieveSubject(String token) {
	  return JWT.require(Algorithm.HMAC256(SECRET_KEY))
			  .build()
			  .verify(token)
			  .getSubject();
  }

 

}
