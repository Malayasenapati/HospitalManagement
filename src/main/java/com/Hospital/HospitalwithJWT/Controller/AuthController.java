package com.Hospital.HospitalwithJWT.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Hospital.HospitalwithJWT.DTO.LonginReqDto;
import com.Hospital.HospitalwithJWT.Service.AuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
	private AuthService authService;
	
//	@PostMapping("/signup")
//	public String Signup(@RequestBody LonginReqDto signupreqdto) {
//		return AuthService.signup(signup);
//	}
}
