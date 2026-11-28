package com.abhinay.RESTAPI;

import java.util.List;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("employees")
public class EmployeeResource {
	
	EmployeeRepository employees = new EmployeeRepository();

	@GET
	@Produces({MediaType.APPLICATION_XML,MediaType.APPLICATION_JSON})
	public List<Employee> getEmployees() {
		
		System.out.println("Called...");
		
		//	Employee emp1 = new Employee();
		//	emp1.setEmp_id(101);
		//	emp1.setName("Abhinay");
		//	emp1.setAge(23);
		//	emp1.setRole("Developer");
		//
		//	Employee emp2 = new Employee();
		//	emp2.setEmp_id(102);
		//	emp2.setName("Varshini");
		//	emp2.setAge(22);
		//	emp2.setRole("ETL Developer");
		//	
		//	List<Employee> employees = Arrays.asList(emp1, emp2);
		
		return employees.getEmployees();
		
	}
	
	@GET
	@Path("employee/{emp_id}")
	@Produces({MediaType.APPLICATION_XML,MediaType.APPLICATION_JSON})
	public Employee getEmployee(@PathParam("emp_id") int id) {

		return employees.getEmployee(id);

	}
	
	@POST
	@Path("employee")
	@Consumes({MediaType.APPLICATION_XML,MediaType.APPLICATION_JSON})
	public Employee createEmployee(Employee emp) {
		
		System.out.println(emp);
		employees.insertEmployee(emp);
		
		return emp;
	}

	@PUT
	@Path("employee")
	@Consumes({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
	public Employee updateEmployee(Employee emp) {
		
		
		if(employees.getEmployee(emp.getEmp_id()).getEmp_id() == 0) {
			employees.insertEmployee(emp);
		}else {
			employees.updateEmployee(emp);
		}
		
		return emp;
		
	}
	
	@DELETE
	@Path("employee/{emp_id}")
	public Employee deleteEmployee(@PathParam("emp_id") int id) {
		
		Employee employee = employees.getEmployee(id);
		
		if(employee.getEmp_id() != 0) {
			employees.deleteEmployee(employee);
		}
		
	return employee;
	}
}
