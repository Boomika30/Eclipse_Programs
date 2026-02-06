package com.hibernatedemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
	public static void main(String[] args) {
		// It is a class present in org.hibernate.cfg package and it reads the configuration files and establish the database connection details and mappings.
		Configuration configuration = new Configuration().configure();
		// It is an interface present in org.hibernate package, used to create session objects and thread safe 
		SessionFactory sessionFactory = configuration.buildSessionFactory();
		// It is an interface present in org.hibernate package, it opens the connection with db through hibernate framework
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		
		Employee employee = new Employee("Jeni", 20000);
		// session is used to perform CRUD operations
		session.persist(employee);
		
		// when we use transaction means when we perform any operation and based on that operation the changes could happen in the database
		transaction.commit();
		session.close();
	}
}
