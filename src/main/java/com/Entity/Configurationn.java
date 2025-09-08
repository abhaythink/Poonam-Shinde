package com.Entity;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Configurationn {

	@Bean
	public student getbean() {
		return new student();
	}
}
