package com.abhinay.StudentAPI;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Student {
	
	private int student_id;
	private String name;
	private String gender;
	private int age;
	private String department;
	
	
	public int getStudent_id() {
		return student_id;
	}
	public void setStudent_id(int student_id) {
		this.student_id = student_id;
	}
	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	
	
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
	
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	
	@Override
	public String toString() {
		return "Student [student_id=" + student_id + ", name=" + name + ", gender=" + gender + ", age=" + age
				+ ", department=" + department + "]";
	}
	
	

}
