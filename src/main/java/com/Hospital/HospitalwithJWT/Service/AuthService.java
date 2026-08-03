package com.Hospital.HospitalwithJWT.Service;

import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.stereotype.Service;

import com.Hospital.HospitalwithJWT.DTO.LonginReqDto;
import com.Hospital.HospitalwithJWT.DTO.LonginResponseDto;
import com.Hospital.HospitalwithJWT.Entity.UserEntity;
import com.Hospital.HospitalwithJWT.Repository.UserRepository;
import com.Hospital.HospitalwithJWT.Security.AuthUtil;
import com.Hospital.HospitalwithJWT.Security.SignUpRespondsDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
	
	@Autowired
    private AuthenticationManager authmanager;
    private AuthUtil authUtil;
    private UserRepository userRepository;
    
    
    
    public LonginResponseDto login(LonginReqDto longinReqDto) {
        org.springframework.security.core.Authentication authentication = authmanager.authenticate(
            new UsernamePasswordAuthenticationToken(
                longinReqDto.getUsername(),
                longinReqDto.getPassword()
            )
        );

        UserEntity user = (UserEntity) authentication.getPrincipal();
        String token = authUtil.generateAccessToken(user.getUsername());

        return new LonginResponseDto(token, user.getId());
    }
    
    public SignUpRespondsDto signUp(LonginReqDto signUpRequestDto) {
    	
    	UserEntity user = userRepository.save(UserEntity);
    }
}
