package com.Entity;

import org.springframework.stereotype.Component;

@Component
public class By_Type {
	String name;

	public String disp(String name) {
		return "Name IS :" + name;
	}
}
