package com.CID;

import org.springframework.stereotype.Component;

import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@Component
public class CID {
	public void show() {
		System.out.println("These is methods from CID class whose marked with @Named");
	}
}

@Named
@Component
class demo {

	@Inject
	CID c;

	public void display() {
		c.show();
		System.out.println("These is Class in which we use @Inject to inject  object of CID class");
	}
}
