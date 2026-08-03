package com.Hospital.HospitalwithJWT.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Hospital.HospitalwithJWT.DTO.DoctorDTO;
import com.Hospital.HospitalwithJWT.Entity.DoctorEntity;

@Repository
public interface DoctorRepository extends JpaRepository<DoctorEntity, Long> {

   
	public String save(DoctorDTO doctorDto);
}