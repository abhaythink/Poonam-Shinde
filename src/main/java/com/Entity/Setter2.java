package com.Entity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Setter2 {
	Setter1 s;
	int age;

	@Autowired
	public void setName(Setter1 s1) {
		this.s = s1;
	}

	public String age(int age) {
		return s.setname("Chirag") + "\nAge IS " + age;
	}
}
