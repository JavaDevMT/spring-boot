package com.myproject.jwt.model;

import java.util.Date;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

public class JwtImpl 
{
	String secret = "myprojectspringbootrestapiClasses123";
 public String generateToken(UserLogin user)
 {
	 //generate token using user information and token information
    return   Jwts
			 .builder()
			 .subject(user.getUsername())
			 .issuer("Madhurithinnaluri")
			 .issuedAt(new Date(System.currentTimeMillis()))
			 .expiration(new Date(System.currentTimeMillis()+300000))
			 .signWith(Keys.hmacShaKeyFor(secret.getBytes()))
			 .compact();
	          }
 // validate token 
  public Boolean isValidToken(String token) 
  { 
	  try {
	  Jwts
	  .parser().verifyWith(Keys.hmacShaKeyFor(secret.getBytes())).build().parseSignedClaims(token);
      return true;
	  }catch (Exception e)
	  {
    	 return false; 
	  }
}
}

