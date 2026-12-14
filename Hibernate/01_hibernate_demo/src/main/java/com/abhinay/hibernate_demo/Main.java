package com.abhinay.hibernate_demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
        
    	// Employee emp = new Employee();
    	
    	// emp.setEmp_id(123);
    	// emp.setName("Abhinay");
    	// emp.setAge(23);
    	// emp.setDepartment("Development");
    	
    	Configuration config = new Configuration();
    	config.addAnnotatedClass(com.abhinay.hibernate_demo.Employee.class);
    	config.configure();
    	
    	SessionFactory factory = config.buildSessionFactory();
    	
    	Session session = factory.openSession();
    	
    	// Transaction transaction = session.beginTransaction();


		Employee
    	
    	session.persist(emp);
    	
    	transaction.commit();
    	
    	session.close();
    	factory.close();
    	
    	
    }
}
