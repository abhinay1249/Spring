package com.abhinay.RESTAPI;

public class Employee {
	
	private int emp_id;
	private String name;
	private int age;
	private String role;
	
	
	public int getEmp_id() {
		return emp_id;
	}
	public void setEmp_id(int emp_id) {
		this.emp_id = emp_id;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	
	public Employee(int emp_id, String name, int age, String role) {
		this.emp_id = emp_id;
		this.name = name;
		this.age = age;
		this.role = role;
	}

}
