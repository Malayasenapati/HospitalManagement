package com.Hospital.HospitalwithJWT.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.Hospital.HospitalwithJWT.DTO.PatientDTO;
import com.Hospital.HospitalwithJWT.Entity.PatientEntity;
import com.Hospital.HospitalwithJWT.Service.PatientService;

@RestController
public class PatientController {
	@Autowired
	public PatientService patientService;
	
	@GetMapping("/getAllPatient")
	public List<PatientEntity> getAll(){
		return patientService.getAll();
	}
	@PostMapping("/savePatient")
	public ResponseEntity<PatientEntity> save(@RequestBody PatientDTO patientDto) {
		return patientService.save(patientDto);
	
	}
}
