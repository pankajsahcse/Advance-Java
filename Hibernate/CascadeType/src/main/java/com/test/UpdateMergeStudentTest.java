package com.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.model.Address;
import com.model.Student;

public class UpdateMergeStudentTest {

	public static void main(String[] args) {

		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session session = sf.openSession();
		Transaction tr = session.beginTransaction();
		
		
		Student s1= new Student(
			    555,
			    "POJO",
			    new Address(111, "SwitzerLand", "Maharashtra", "India", null),
			    95,
			    89
			);
		 session.merge(s1);
		// if we update student then we need to update address also
		// because we have added CascadeTyle.All in Student class we don't have update 
		
		//Student s = session.find(Student.class, 555); // persistent
		//s.setSname("Sergio");
		//s.setM1(95);

		// update associated address
		//Address addr = s.getAddr();
		//addr.setCity("SwitzerLand");

		tr.commit();
		session.close();

	}

}
