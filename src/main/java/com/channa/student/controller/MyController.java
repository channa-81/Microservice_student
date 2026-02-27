package com.channa.student.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.channa.student.dto.Student;
import com.channa.student.service.Student_Service;

import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class MyController {
	

	private final Student_Service service;
	
	@PostMapping("/insert")
	@ResponseStatus(code = HttpStatus.OK)
	public String insert(@RequestBody Student student) {
		return service.insert(student);
	}
	
	@GetMapping("/fetch/{id}")
	@ResponseStatus(code = HttpStatus.OK)
	public Optional<Student> fetch(@PathVariable int id) {
		return service.fetch(id);		
	}
}
