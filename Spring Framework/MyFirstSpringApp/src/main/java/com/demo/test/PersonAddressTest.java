package com.demo.test;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.demo.model.Person;

public class PersonAddressTest {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("springconfig2.xml");

		Person per = context.getBean("per", Person.class);

		System.out.println(per);

		System.out.println("++++++++++++++++++++++++++++++++++");

		Person p = context.getBean("per1", Person.class);

		System.out.println(p);

		context.close();
	}
}
