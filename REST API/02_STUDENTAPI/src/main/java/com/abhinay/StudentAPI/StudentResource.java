package com.abhinay.StudentAPI;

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

@Path("students")
public class StudentResource {
	
	StudentRepository studentRepo = new StudentRepository();

	
	@GET
	@Produces({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
	public List<Student> getStudents(){
	
		return studentRepo.getStudents();
		
	}
	
	@GET
	@Path("student/{student_id}")
	@Produces({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
	public Student getStudent(@PathParam("student_id") int id) {
		
		return studentRepo.getStudent(id);
		
	}
	
	@POST
	@Path("student")
	@Consumes({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
	public Student createStudent(Student stud) {
		
		System.out.println(stud);
		
		studentRepo.insertStudent(stud);
		
		return stud;
		
	}
	
	@PUT
	@Path("student")
	@Consumes({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
	public Student updateStudent(Student stud) {
		
		if(studentRepo.getStudent(stud.getStudent_id()).getStudent_id() == 0) {
			studentRepo.insertStudent(stud);
		}else {
			studentRepo.updateStudent(stud);
		}
		
		return stud;
		
	}
	
	@DELETE
	@Path("student/{student_id}")
	public Student deleteStudent(@PathParam("student_id") int id) {
		
		Student stud = studentRepo.getStudent(id);
		
		if(stud.getStudent_id()!=0) {
			studentRepo.deleteStudent(stud);
		}
		
		return stud;
	}
	
}
