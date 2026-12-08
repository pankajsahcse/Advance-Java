package com.demo.test;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.demo.model.Person;


public class PersonTest {

	public static void main(String[] args) {

		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("springconfig2.xml");

		Person p = context.getBean("person", Person.class);
		System.out.println(p);
		
		context.close();
	}

}
