package com.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.model.HelloWorld;
import com.model.MyUser;
import com.model.Product;

public class HelloWorldTest {

	public static void main(String[] args) {

//		ApplicationContext cntx = new ClassPathXmlApplicationContext("springconfig.xml");
//		System.out.println("After ApplicationContext");
//		
//		HelloWorld hlw = (HelloWorld) cntx.getBean("hwlbean");
//		System.out.println(hlw.sayHello());
//
//		((ClassPathXmlApplicationContext) cntx).close();

		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("springconfig.xml");

		HelloWorld obj = context.getBean("hwlbean", HelloWorld.class);

		System.out.println(obj.sayHello());

		context.close();
		
		
		System.out.println("----------------------------------------------------");

		ClassPathXmlApplicationContext context2 = new ClassPathXmlApplicationContext("springconfig.xml");

		MyUser u1 = context2.getBean("u1", MyUser.class); // Scope - Singleton

		System.out.println(u1);
		
		System.out.println("----------------------------------------------------");

		MyUser u2 = context2.getBean("u2", MyUser.class); // Scope - Prototype

		System.out.println(u2);
		
		System.out.println("----------------------------------------------------");

		MyUser u3 = context2.getBean("u3", MyUser.class); // Constructor Injection

		System.out.println(u3);

		context2.close();
		
		System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++");

		ClassPathXmlApplicationContext context3 = new ClassPathXmlApplicationContext("springconfig.xml");
		
		System.out.println("By usign scope prototype, Whenever you call getBean(p1), Spring creates a new Product object.");
		
	    Product p = context3.getBean("p1", Product.class); // other bean used in another bean using ref
	    
	    System.out.println(p);
		
		context3.close();


	}

}
