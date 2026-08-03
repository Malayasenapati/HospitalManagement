package com.Hospital.HospitalwithJWT.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.Hospital.HospitalwithJWT.DTO.DoctorDTO;
import com.Hospital.HospitalwithJWT.Entity.DoctorEntity;
import com.Hospital.HospitalwithJWT.Repository.DoctorRepository;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class DoctorService{
	@Autowired
    private DoctorRepository doctorRepository;
    
    public List<DoctorEntity> getDoctor() {
    	return doctorRepository.findAll();
    }
    public ResponseEntity<DoctorEntity> save(@RequestBody DoctorDTO doctorDto) {
    	DoctorEntity doctorEntity = new DoctorEntity();
    	doctorEntity.get(doctorDto.getId());
    	doctorEntity.setName(doctorDto.getName());
    	doctorEntity.setSpecialization(doctorDto.getSpecialization());
    	return ResponseEntity.ok(doctorEntity);
    }
}