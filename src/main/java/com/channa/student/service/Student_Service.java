package com.channa.student.service;

import java.util.Optional;

import com.channa.student.dto.Student;


public interface Student_Service {
	public String insert(Student student);

	public Optional<Student> fetch(int id);
}
