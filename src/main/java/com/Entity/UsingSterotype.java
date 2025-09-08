package com.Entity;

import org.springframework.stereotype.Component;

@Component
public class UsingSterotype {
	String name;

	public String setname(String name) {
		return "Name IS :"+name;
	}
}
