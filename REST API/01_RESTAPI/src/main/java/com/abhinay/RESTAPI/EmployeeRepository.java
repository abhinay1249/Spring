package com.abhinay.RESTAPI;

import java.util.ArrayList;
import java.util.List;

public class EmployeeRepository {

	List<Employee> employees;
	
	public EmployeeRepository() {
		
		employees = new ArrayList<>();
		
		Employee emp1 = new Employee();
		emp1.setEmp_id(101);
		emp1.setName("Abhinay");
		emp1.setAge(23);
		emp1.setRole("Developer");
	
		Employee emp2 = new Employee();
		emp2.setEmp_id(102);
		emp2.setName("Varshini");
		emp2.setAge(22);
		emp2.setRole("ETL Developer");
		
		
		employees.add(emp1);
		employees.add(emp2);
		
	}
	
	public List<Employee> getEmployees() {
		return employees;
	}
	
	public Employee getEmployee(int emp_id) {
		
		for(Employee emp : employees) {
			if(emp.getEmp_id() == emp_id) {
				return emp;
			}
		}
		
		return new Employee();
		
	}

	public void insertEmployee(Employee emp1) {
		
		employees.add(emp1);
		
	}
}
