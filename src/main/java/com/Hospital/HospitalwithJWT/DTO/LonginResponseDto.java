package com.Hospital.HospitalwithJWT.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LonginResponseDto {
	
	public LonginResponseDto(String token, Long id) {
		// TODO Auto-generated constructor stub
	}
	String jwt;
	Long userId;
}
