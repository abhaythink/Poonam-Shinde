package com.Entity;

import org.springframework.stereotype.Component;

@Component
public class Student_By_Type1 {

	String name;

	public String info(String name) {
		return "Student Name IS " + name;
	}
}
