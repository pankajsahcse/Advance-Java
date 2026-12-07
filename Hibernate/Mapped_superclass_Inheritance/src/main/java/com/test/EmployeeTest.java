package com.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.model.Developer;
import com.model.Manager;

public class EmployeeTest {

	public static void main(String[] args) {
		
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session session = sf.openSession();
		Transaction tr = session.beginTransaction();
		
		Developer d = new Developer(1,"Sergio","Java");
		Manager m = new Manager(2,"Robin",30);
		
		session.persist(d);
		session.persist(m);
		
		tr.commit();
		
		session.close();
		sf.close();
		
	}

}
