package com.jsp.School.ManagementS.Repo;


import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.School.ManagementS.Entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {}