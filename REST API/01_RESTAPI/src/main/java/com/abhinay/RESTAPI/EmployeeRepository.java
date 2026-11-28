package com.abhinay.RESTAPI;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EmployeeRepository {

	Connection connect = null;
	
	public EmployeeRepository() {
		
		String url = "jdbc:postgresql://localhost:5432/Production";
		String username = "postgres";
		String password = "Prolim@1234567890"; 
		
		try {
			
			Class.forName("org.postgresql.Driver");
			
			connect = DriverManager.getConnection(url, username, password);
				
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public List<Employee> getEmployees() {
		
		List<Employee> employees = new ArrayList<>();
		
		try {
			
			Statement stmt = connect.createStatement();
			
			String sql = "SELECT * FROM RESTAPI.EMPLOYEES";
			
			ResultSet rs = stmt.executeQuery(sql);
			
			while(rs.next()) {
				
				Employee emp = new Employee();
				
				emp.setEmp_id(rs.getInt(1));
				emp.setName(rs.getString(2));
				emp.setAge(rs.getInt(3));
				emp.setRole(rs.getString(4));
				
				employees.add(emp);
				
			}
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return employees;
	
	}
	
	public Employee getEmployee(int emp_id) {
		
		Employee emp = new Employee();
		
		try {
			
			Statement stmt = connect.createStatement();
			
			String sql = "SELECT * FROM RESTAPI.EMPLOYEES WHERE EMP_ID = " + emp_id + ";";
			
			ResultSet rs = stmt.executeQuery(sql);
			
			while(rs.next()) {
				
				emp.setEmp_id(rs.getInt(1));
				emp.setName(rs.getString(2));
				emp.setAge(rs.getInt(3));
				emp.setRole(rs.getString(4));
				
			}
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return emp;
		
	}

	public void insertEmployee(Employee emp) {
		
		String sql = "INSERT INTO RESTAPI.EMPLOYEES VALUES (?,?,?,?);";
		
		try {
			
			PreparedStatement pstmt = connect.prepareStatement(sql);
			
			pstmt.setInt(1, emp.getEmp_id());
			pstmt.setString(2, emp.getName());
			pstmt.setInt(3, emp.getAge());
			pstmt.setString(4, emp.getRole());
			
			pstmt.executeUpdate();
				
		} catch (Exception e) {
			e.printStackTrace();
		}
	
	}

	public void updateEmployee(Employee emp) {
		
		String sql = "UPDATE RESTAPI.EMPLOYEES SET AGE = ?, ROLE = ? WHERE EMP_ID = ?";
		
		try {
			
			PreparedStatement pstmt = connect.prepareStatement(sql);
			
			pstmt.setInt(1, emp.getAge());
			pstmt.setString(2, emp.getRole());
			pstmt.setInt(3, emp.getEmp_id());
			
			pstmt.executeUpdate();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	public void deleteEmployee(Employee emp) {
		
		String sql = "DELETE FROM RESTAPI.EMPLOYEES WHERE EMP_ID = ?";
		
		try {
			
			PreparedStatement pstmt = connect.prepareStatement(sql);
			
			pstmt.setInt(1, emp.getEmp_id());
			
			pstmt.executeUpdate();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
