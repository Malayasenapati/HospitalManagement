package com.Hospital.HospitalwithJWT.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Hospital.HospitalwithJWT.Entity.UserEntity;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long>  {

	public UserEntity findByUserName(String username);

}
