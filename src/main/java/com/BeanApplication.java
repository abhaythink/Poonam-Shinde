package com;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class BeanApplication {

	public static void main(String[] args) {
		SpringApplication.run(BeanApplication.class, args);
//		ConfigurableApplicationContext context = SpringApplication.run(BeanApplication.class, args);
//		// Do your work...
//		context.close(); // triggers @PreDestroy
	}

}
