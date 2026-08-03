package com.Hospital.HospitalwithJWT.Service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.Hospital.HospitalwithJWT.DTO.PatientDTO;
import com.Hospital.HospitalwithJWT.Entity.PatientEntity;
import com.Hospital.HospitalwithJWT.Repository.PatientRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PatientService {
	@Autowired
	private PatientRepository patientRepository;
	
	public List<PatientEntity> getAll(){
		return patientRepository.findAll();
	}
	
	public ResponseEntity<PatientEntity> save(PatientDTO patientDto) {

        // DTO → ENTITY conversion
        PatientEntity patient = new PatientEntity();
        patient.setName(patientDto.getName());
        patient.setAge(patientDto.getAge());
        patient.setDisease(patientDto.getDisease());

        // SAVE ENTITY (IMPORTANT FIX)
        patientRepository.save(patient);

        return ResponseEntity.ok(patient);
    }
    
}