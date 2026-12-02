package com.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.model.Product;


public class ProductTest {

	public static void main(String[] args) {
	
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		
		Session session = sf.openSession();
		
		Product p1 = new Product("Laptop", 10);
		Product p2 = new Product("PC", 20);
		
		Transaction tr = session.beginTransaction();
		
		session.persist(p1);
		session.persist(p2);
		
		tr.commit();
		
		session.close();
		
		
		System.out.println("Now Retriving the Data ");
		
		Session session1 = sf.openSession();
		
		Transaction tr1 = session1.beginTransaction();
		
		 System.out.println("Before get");
		 
		 Product receiveProduct = session1.find(Product.class, 1);
		 
		 System.out.println("After get");
		 
		 System.out.println(receiveProduct.getPname() +  " " + receiveProduct.getPid());
		 
		 tr1.commit();
		 
		 session1.close();
		 
		 sf.close();

	}

}
