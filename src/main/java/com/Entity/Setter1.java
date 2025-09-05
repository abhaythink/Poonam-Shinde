package com.Entity;

import org.springframework.stereotype.Component;

@Component
public class Setter1 {
	String name;

	public String setname(String name) {
		return "Name Is " + name;
	}
}
