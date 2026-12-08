package com.demo.test;

import java.util.Locale;
import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ResourceBundlingTestUsingClass {

	public static void main(String[] args) {

		ApplicationContext ctx = new AnnotationConfigApplicationContext(MySpringConfiguration.class);

		Scanner sc = new Scanner(System.in);

		System.out.println("""
				1. United States
				2. French
				3. Hindi
				4. Bhojpuri
				5. Other
				""");

		System.out.print("Enter your choice: ");
		int choice = sc.nextInt();

		Locale locale;

		MessageSource ms = ctx.getBean("messageSource", MessageSource.class);

		switch (choice) {

		case 1 -> {
			locale = Locale.US;
		}

		case 2 -> {
			locale = Locale.FRANCE;
		}

		case 3 -> {
			locale = new Locale("hi", "IN");
		}

		case 4 -> {
			locale = new Locale("bho", "IN");
		}

		default -> {
			locale = Locale.ROOT;
		}
		}

		System.out.println("Language : " + locale.getLanguage() + " Country : " + locale.getCountry());

		String m1 = ms.getMessage("msg.pay", null, locale);

		String m2 = ms.getMessage("msg.welcome", new Object[] { "Raaz" }, locale);

		String m3 = ms.getMessage("msg.data", null, locale);

		String m4 = ms.getMessage("msg.currency", null, locale);

		System.out.println(m1);
		System.out.println(m2);
		System.out.print(m3 + " : ");

		double billamt = sc.nextDouble();

		String m5 = ms.getMessage("msg.result", new Object[] { billamt, m4 }, locale);

		System.out.println(m5);

		sc.close();

		((AnnotationConfigApplicationContext) ctx).close();
	}
}