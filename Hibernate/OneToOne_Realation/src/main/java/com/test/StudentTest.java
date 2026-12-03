package com.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.model.Address;
import com.model.Student;

public class StudentTest {

	public static void main(String[] args) {

		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session session = sf.openSession();
		Transaction tr = session.beginTransaction();

		Address addr1 = new Address(11, "Pune", "Maharashtra", "India");
		Address addr2 = new Address(22, "Pune", "Maharashtra", "India");

		Student s = new Student(100, "Pankaj", addr1, 88, 89);
		Student s1 = new Student(110, "Pawan", addr2, 87, 90);

		session.persist(addr1);
		session.persist(addr2);

		session.persist(s);
		session.persist(s1);

		tr.commit();
		session.close();
		
		// to retrieve the object
		Session session1 = sf.openSession();
		Transaction tr1 = session1.beginTransaction();
		Student retriveStudent = session1.find(Student.class, 10);
		
		tr1.commit();
		
		System.out.println(retriveStudent);
		sf.close();

	}
	/*
	If We use find Method to retrieve the data then it will do join with another table 
	Because find is an eager method, to over come this, use @OneToOne(fetch = FetchType.Lazy)
   */
}
