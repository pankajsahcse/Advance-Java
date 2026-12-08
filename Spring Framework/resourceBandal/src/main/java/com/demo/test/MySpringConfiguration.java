package com.demo.test;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;

@Configuration
public class MySpringConfiguration {
	@Bean
	public ResourceBundleMessageSource messageSource() {
		System.out.println("RosourcebundleMessageSource created");

		ResourceBundleMessageSource ms = new ResourceBundleMessageSource();

		ms.setBasename("messages");
		ms.setDefaultEncoding("UTF-8");
		ms.setFallbackToSystemLocale(false);

		return ms;

	}
}
