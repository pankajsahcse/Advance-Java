package com.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.model.MyUser;

public class MyUserTest {

	public static void main(String[] args) {

		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session session = sf.openSession();
		
		MyUser u1 = new MyUser(101, "Pankaj", "11111", "pk@gmail.com"); // transient
		MyUser u2 = new MyUser(102, "Adheesh", "22222", "ak@gmail.com\""); // transient
		MyUser u3 = new MyUser(103, "Kunal", "33333", "kp@gmail.com"); // transient

		Transaction tr = session.beginTransaction();
		session.persist(u1); // persistent state
		session.persist(u2); // persistent state
		
		tr.commit();
		session.close();
		sf.close();

	}

}
