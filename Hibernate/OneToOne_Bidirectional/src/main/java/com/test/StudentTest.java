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

		Address addr1 = new Address(1111, "Pune", "Maharashtra", "India", null);
		Address addr2 = new Address(2222, "Pune", "Maharashtra", "India", null);

		Student s = new Student(10000, "Pankaj", addr1, 88, 89);
		Student s1 = new Student(11000, "Pawan", addr2, 87, 90);

		addr1.setS(s);
		addr2.setS(s1);

		//session.persist(addr1);
		//session.persist(addr2);

		//session.persist(s);
		//session.persist(s1);

		tr.commit();
		session.close();

		// to retrieve the object
		Session session1 = sf.openSession();
		Transaction tr1 = session1.beginTransaction();
		
		
		Student retriveStudent = session1.find(Student.class, 11000);

		tr1.commit();

		// Here From Student to Address Find (Bidirectional)
		System.out.println(retriveStudent);
		System.out.println(retriveStudent.getAddr());
	

		
		
		
		System.out.println("To Retrive the data from Address Side");

		Session sess2 = sf.openSession();
		Transaction tr2 = sess2.beginTransaction();

		Address retriveAddress = sess2.find(Address.class, 1111);
		
		tr2.commit();
		
		// Here From Address to Student Find (Bidirectional)
		System.out.println(retriveAddress);
		System.out.println(retriveAddress.getS());
		System.out.println(retriveAddress.getS().getSname());
		
		sess2.close();
		sf.close();

	}
	/*
	 * If We use find Method to retrieve the data then it will do join with another
	 * table Because find is an eager method, to over come this, use @OneToOne(fetch
	 * = FetchType.Lazy)
	 */
}
