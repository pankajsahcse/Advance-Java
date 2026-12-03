package com.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.model.Student;

public class TestFetchType {

	public static void main(String[] args) {
		
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session session = sf.openSession();
		Transaction tr = session.beginTransaction();
		
		System.out.println("before read");
		
		Student s=session.getReference(Student.class, 1000);

		System.out.println("After  read");
		
		System.out.println("Student Name : "+s.getSname() + "," + "Student Id :"+s.getSid());
		System.out.println(s.getAddr());
		
		 System.out.println(s);
		 
		tr.commit();
		session.close();
		sf.close();
	}
	/*
	getReferance is a Lazy type so, jab jiski requirement vo aayega us time 
	Here Join nhi hoga */

}
