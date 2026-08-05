package com.Hospital.HospitalwithJWT.Security;

import org.springframework.beans.factory.annotation.Autowired;

import com.Hospital.HospitalwithJWT.Entity.UserEntity;
import com.Hospital.HospitalwithJWT.Repository.UserRepository;

import lombok.Data;

@Data
public class SignUpRespondsDto {
	
		private Long id;
		private String username;
		
		@Autowired
		UserRepository userRepo;
		
		
		
		
}
