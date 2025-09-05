package com.Entity;

import org.springframework.stereotype.Component;

@Component
public class UsingConstructor2 {

	UsingConstructor1 c;

	UsingConstructor2(UsingConstructor1 c) {
		this.c = c;
	}

	public String run() {

		return c.engin() + "\nCar Is Running______";
	}

}
