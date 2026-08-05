package com.Hospital.HospitalwithJWT.Security;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.nio.charset.StandardCharsets;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.security.Keys;

@Component
public class AuthUtil {
	
	@org.springframework.beans.factory.annotation.Value("${jwt.secretkey")
	private String jwtSecretkey;
	private SecretKey getSecretkeyKey() {
		return Keys.hmacShaKeyFor(jwtSecretkey.getBytes(StandardCharsets.UTF_8));
	}
	
	

	public String generateAccessToken(String username) {
	    return Jwts.builder()
	            .setSubject(username)
	            .setIssuedAt(new Date())
	            .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) 
	            .signWith(getSecretkeyKey())
	            .compact();
	}
}
