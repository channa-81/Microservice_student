package com.channa.student.service;

import com.channa.student.dto.Student;
import com.channa.student.repository.StudentRepo;
import lombok.RequiredArgsConstructor;
import java.util.Optional;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class StudentService implements Student_Service {

	private final StudentRepo repo;
	
	@Override
	public String insert(Student student) {
		repo.save(student);
		return "Data Saved Success";
	}

	@Override
	public Optional<Student> fetch(int id) {
		Optional<Student> student  = repo.findById(id);
		return student;
	}
	

}
