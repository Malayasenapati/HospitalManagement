package com.jsp.School.ManagementS.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.jsp.School.ManagementS.Entity.Student;
import com.jsp.School.ManagementS.Service.StudentService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> add(@RequestBody Student student) {
        service.save(student);
        return new ResponseEntity<Student>(student,HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAll() {
    	List<Student> all = service.getAll();
    	return new ResponseEntity<List<Student>>(all,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        Optional<Student> opt = Optional.ofNullable(service.getById(id));
        if (opt.isPresent()) return new ResponseEntity<Student>(opt.get(),HttpStatus.FOUND);
        else return new ResponseEntity<Student>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
    	if(service.getById(id) !=null) {service.delete(id); return new ResponseEntity<String>("Deleted",HttpStatus.OK);}
    	else return new ResponseEntity<String>("Not Exist in this ID",HttpStatus.NOT_FOUND);
    	
        
    }
}