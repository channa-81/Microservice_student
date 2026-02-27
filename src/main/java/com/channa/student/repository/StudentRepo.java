package com.channa.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.channa.student.dto.Student;


public interface StudentRepo extends JpaRepository<Student, Integer> {
	
}
