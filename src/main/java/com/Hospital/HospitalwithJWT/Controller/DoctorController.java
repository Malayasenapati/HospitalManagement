package com.Hospital.HospitalwithJWT.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.Hospital.HospitalwithJWT.DTO.DoctorDTO;
import com.Hospital.HospitalwithJWT.Entity.DoctorEntity;
import com.Hospital.HospitalwithJWT.Service.DoctorService;
@RestController
public class DoctorController {
	@Autowired
	private DoctorService doctorService;
	
	@GetMapping("/doctor")
	public List<DoctorEntity> getAll(){
		return doctorService.getDoctor();
	}
	@PostMapping("/save")
	public ResponseEntity<DoctorEntity> saved(@RequestBody DoctorDTO doctorDto) {
		return doctorService.save(doctorDto);
	}
}
