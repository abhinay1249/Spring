package com.abhinay.StudentAPI;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class StudentRepository {
	
	Connection connect = null;
	
	public StudentRepository() {
		
		String url = "jdbc:postgresql://localhost:5432/Production";
		String username = "postgres";
		String password = "Prolim@1234567890";
		
		try {
			
			Class.forName("org.postgresql.Driver");
			
			connect = DriverManager.getConnection(url, username, password);
			
		} 
		
		catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	public List<Student> getStudents() {
		
		List<Student> students = new ArrayList<>();
		
		String sql = "SELECT * FROM RESTAPI.STUDENTS";
		
		Statement stmt = null;
		ResultSet rs = null;
		
		
		try {
			
			stmt = connect.createStatement();
			
			rs = stmt.executeQuery(sql);
			
			while(rs.next()) {
				
				Student stud = new Student();
			
				stud.setStudent_id(rs.getInt(1));
				stud.setName(rs.getString(2));
				stud.setGender(rs.getString(3));
				stud.setAge(rs.getInt(4));
				stud.setDepartment(rs.getString(5));
				
				students.add(stud);
			
			}
		
		} 
		catch (Exception e) {
			e.printStackTrace();
		} 
		finally {
			
			try {
				
				if(rs!=null) {
					rs.close();
				}
				if(stmt!=null) {
					stmt.close();
				}
				
			} 
			catch (SQLException e) {
				e.printStackTrace();
			}	
		}
		
		return students;
		
	}
	
	public Student getStudent(int student_id) {
		
		Student stud = new Student();
		
		String sql = "SELECT * FROM RESTAPI.STUDENTS WHERE STUDENT_ID = " + student_id + ";";
		
		Statement stmt = null;
		ResultSet rs = null;
		
		try {
			
			stmt = connect.createStatement();
			
			rs = stmt.executeQuery(sql);
			
			while(rs.next()) {
			
				stud.setStudent_id(rs.getInt(1));
				stud.setName(rs.getString(2));
				stud.setGender(rs.getString(3));
				stud.setAge(rs.getInt(4));
				stud.setDepartment(rs.getString(5));
			
			}
			
		} 
		catch (Exception e) {
			e.printStackTrace();
		} 
		finally {
			
			try {
				
				if(rs!=null) {
					rs.close();
				}
				if(stmt!=null) {
					stmt.close();
				}
				
			} 
			catch (SQLException e) {
				e.printStackTrace();
			}	
		}
		
		return stud;
		
	}
	
	public void insertStudent(Student stud) {
		
		PreparedStatement pstmt = null;
		
		String sql = "INSERT INTO RESTAPI.STUDENTS VALUES(?,?,?,?,?);";
		
		try {
			
			pstmt = connect.prepareStatement(sql);
			
			pstmt.setInt(1, stud.getStudent_id());
			pstmt.setString(2, stud.getName());
			pstmt.setString(3, stud.getGender());
			pstmt.setInt(4, stud.getAge());
			pstmt.setString(5, stud.getDepartment());
			
			pstmt.executeUpdate();
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			
			try {
				if(pstmt!=null) {
					pstmt.close();
				}
			} catch(Exception e) {
				e.printStackTrace();
			}
		}
		
	}

	public void updateStudent(Student stud) {
		
		PreparedStatement pstmt = null;
		
		String sql = "UPDATE RESTAPI.STUDENTS SET AGE = ?, DEPARTMENT = ? WHERE STUDENT_ID = ?;";
		
		try {
			
			pstmt = connect.prepareStatement(sql);
			
			pstmt.setInt(3, stud.getStudent_id());
//			pstmt.setString(2, stud.getName());
//			pstmt.setString(3, stud.getGender());
			pstmt.setInt(1, stud.getAge());
			pstmt.setString(2, stud.getDepartment());
			
			pstmt.executeUpdate();
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		finally {
			
			try {
				if(pstmt!=null) {
					pstmt.close();
				}
			} catch(Exception e) {
				e.printStackTrace();
			}
		}
		
	}

	public void deleteStudent(Student stud) {
		
		PreparedStatement pstmt = null;
		
		String sql = "DELETE FROM RESTAPI.STUDENTS WHERE STUDENT_ID=?";
		
		try {
			
			pstmt = connect.prepareStatement(sql);
			
			pstmt.setInt(1, stud.getStudent_id());
			
			pstmt.executeUpdate();
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		finally {
			
			try {
				if(pstmt!=null) {
					pstmt.close();
				}
			} catch(Exception e) {
				e.printStackTrace();
			}
		}
		
	}

}
