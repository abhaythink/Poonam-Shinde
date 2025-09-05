package com.Entity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student_By_Type2 {
	@Autowired
	Student_By_Type1 s1;

	int age;

	public String sinfo(int age) {
		System.out.println(s1.info("Poonam Shinde"));
		return "Student Age IS : " + age;
	}

}
