package com;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;

import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class Application {
//	 @Autowired
//	    private JdbcTemplate jdbc;
	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

//	// This method will run after the Spring context is initialized
//	@PostConstruct
//	public void testConnection() {
//		Integer result = jdbc.queryForObject("SELECT 1", Integer.class);
//		System.out.println("Database test result: " + result);
//	}
}
