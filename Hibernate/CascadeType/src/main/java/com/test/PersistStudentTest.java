package com.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.model.Address;
import com.model.Student;

public class PersistStudentTest {

	public static void main(String[] args) {
		
		SessionFactory sf=new Configuration().configure().buildSessionFactory();
		Session session=sf.openSession();
		Transaction tr=session.beginTransaction();
		
		Address addr=new Address(105, "Mumbai","Maharashtra","India",null);
		Address addr1=new Address(205, "Srilanka","Maharashtra","India",null);
		
		Student s=new Student(555,"Raaz",addr,88,89);
		Student s1=new Student(666,"Me",addr1,87,90);
		
		addr.setS(s);
		addr1.setS(s1);
		
//		session.persist(addr);
//		session.persist(addr1);
//		if we persist student then we need to persist address also
//		because we have added CascadeTyle.All in Student class we don't do persist address
		
		session.persist(s);
		session.persist(s1);
		
		tr.commit();
		session.close();
		
		sf.close();
		

	}

}
