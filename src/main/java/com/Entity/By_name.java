package com.Entity;

import org.springframework.stereotype.Component;

@Component("Name")
public class By_name {
	String name;

	public String getname(String name) {
		return "Name Is :" + name;
	}
}
