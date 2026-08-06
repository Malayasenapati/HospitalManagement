package com.jsp.School.ManagementS;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.jsp.School.ManagementS.Repo.StudentRepository;

@SpringBootTest
class SchoolManagementSApplicationTests {

	@Autowired
	private StudentRepository studentRepo;
	@Test
	public void contextLoads() {
		
		assertEquals(2, 1+1);
		assertNotNull(studentRepo.findById((long)2));
	}

}
