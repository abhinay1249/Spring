package com.abhinay;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentResource {
	
	@Autowired
	StudentRepository studentRepo;
	
	@GetMapping("students")
	public List<Student> getStudents(){
		
		List<Student> students = (List<Student>) studentRepo.findAll();
		
		return students;
		
	}

}
