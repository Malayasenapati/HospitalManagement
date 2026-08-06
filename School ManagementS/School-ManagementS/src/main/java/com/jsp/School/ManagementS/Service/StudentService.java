package com.jsp.School.ManagementS.Service;

import org.apache.juli.logging.Log;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.jsp.School.ManagementS.Entity.Student;
import com.jsp.School.ManagementS.Repo.StudentRepository;

import lombok.extern.slf4j.Slf4j;

import java.lang.System.Logger;
import java.util.List;

@Service
@Slf4j
public class StudentService {
	@Autowired
    private  StudentRepository repo;
	

    private static final org.slf4j.Logger log =
            LoggerFactory.getLogger(StudentService.class);

    public Student save(Student student) {
    	log.info("Save sucessfully");
        return repo.save(student);
    }

    public List<Student> getAll() {
    	log.error("Here you find all the data which against the rule");
        return repo.findAll();
    }

    public Student getById(Long id) {
    	log.warn("Here is the Student By id");
        return repo.findById(id).orElse(null);
    }

    public void delete(Long id) {
    	log.trace("It is deleted i cant be rollback");
        repo.deleteById(id);
    }
}