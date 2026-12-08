package com.test;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.model.Address;
import com.model.Person;

public class PersonTest {

	public static void main(String[] args) {

		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("springconfig.xml");

		Person p = context.getBean("person", Person.class);
		System.out.println(p);
		
		Address ad = context.getBean("address",Address.class);
		System.out.println(ad);
		
		context.close();
	}

}
