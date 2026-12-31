package com.abhinay.hibernate_demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
        
    	// Employee emp = new Employee();
    	
    	// emp.setEmp_id(123);
    	// emp.setName("Abhinay Marise");
    	// emp.setAge(23);
    	// emp.setDepartment("Development");
    	
    	Configuration config = new Configuration();
    	config.addAnnotatedClass(com.abhinay.hibernate_demo.Employee.class);
    	config.configure();
    	
    	SessionFactory factory = config.buildSessionFactory();
    	
    	Session session = factory.openSession();
    	
    	Transaction transaction = session.beginTransaction();

		// -------------- Inserts the data ---------------------

			// session.persist(emp);

		// -------------- Read or Fetch the data -----------------

    		// Employee emp = session.find(Employee.class, 123); // eager fetching
    	
    		// Employee emp1 = session.byId(Employee.class).getReference(123);// lazy fetching
    	
		// -------------- Updates the data ------------------------

			// session.merge(emp);

		// --------------- Deletes the data -----------------------

			Employee emp = session.find(Employee.class, 124);
    	
    		session.remove(emp);

    	transaction.commit();
    	
    	session.close();
    	factory.close();
    	
    }
}
