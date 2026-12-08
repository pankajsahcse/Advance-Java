package com.test;

import java.util.Locale;
import java.util.Scanner;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.MessageSource;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ResourceBundlingTest {

	public static void main(String[] args) {

		ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext("springConfig.xml");

		Scanner sc = new Scanner(System.in);

		System.out.println("""
				1. United States (English)
				2. French
				3. Hindi
				4. Bhojpuri
				5. Other
				""");

		System.out.print("Enter your choice: ");
		int choice = sc.nextInt();

		String m1, m2, m3, m4, m5;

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

		case 5 -> {
			locale = Locale.ROOT;
		}

		default -> {
			System.out.println("Invalid choice");
			locale = Locale.ROOT;
		}
		}

		System.out.println("Language : " + locale.getLanguage() + " Country : " + locale.getCountry());

		System.out.println("--------------------------------");

		m1 = ms.getMessage("msg.pay", null, locale);

		m2 = ms.getMessage("msg.welcome", new Object[] { "Raaz" }, locale);

		m3 = ms.getMessage("msg.data", null, locale);

		m4 = ms.getMessage("msg.currency", null, locale);

		System.out.println(m1);
		System.out.println(m2);
		System.out.print(m3 + " : ");

		double billamt = sc.nextDouble();

		m5 = ms.getMessage("msg.result", new Object[] { billamt, m4 }, locale);

		System.out.println(m5);

		sc.close();
		ctx.close();
	}
}