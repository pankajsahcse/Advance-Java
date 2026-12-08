package com.test;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


import com.model.Product;

@Configuration
public class MySpringConfig {

	@Bean
	public Product getProduct() {
		System.out.println("this is get product method");
		return new Product(12, "laptop");

	}

}
