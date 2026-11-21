package com.abhinay.RESTAPI;

import java.util.Arrays;
import java.util.List;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("employees")
public class EmployeeResource {

	System.out.println("Called...");

	@GET
	@Produces(MediaType.APPLICATION_XML)
	public List<Employee> getEmployees() {
		
		List<Employee> employees = Arrays.asList(emp1, emp2, emp3);
		
		return employees;
		
	}
	
}
