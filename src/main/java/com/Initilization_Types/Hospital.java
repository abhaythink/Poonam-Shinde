package com.Initilization_Types;

import org.springframework.stereotype.Component;

@Component
public class Hospital {

	final Patient p;

	Hospital(Patient p) {
		this.p = p;
		System.out.println("Hospital admits patient eagerly...");
	}
}
