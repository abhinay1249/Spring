package com.abhinay;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeResource {
	
	@Autowired
	EmployeeRepository employeeRepo;
	
	@RequestMapping("employees")
	public List<Employee> getEmployees(){
		
		List<Employee> employees =(List<Employee>) employeeRepo.findAll();
		
		return employees;
		
	}

}
