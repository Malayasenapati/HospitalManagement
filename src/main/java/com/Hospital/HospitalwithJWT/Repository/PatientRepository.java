package com.Hospital.HospitalwithJWT.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Hospital.HospitalwithJWT.DTO.PatientDTO;
import com.Hospital.HospitalwithJWT.Entity.PatientEntity;

@Repository
public interface PatientRepository extends JpaRepository<PatientEntity, Long> {


	public String save(PatientDTO patientDto);
}
