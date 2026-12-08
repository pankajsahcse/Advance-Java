package com.test;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.model.Product;

public class ProductTest {

	public static void main(String[] args) {

//		try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(
//				MySpringConfig.class)) {
//
////			Product p = context.getBean(Product.class);
//			
//			Product p = context.getBean("getProduct", Product.class);
//
//			System.out.println(p);

		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(MySpringConfig.class);

		Product p = context.getBean("getProduct", Product.class);

		System.out.println(p);

		context.close(); 

	}

}
