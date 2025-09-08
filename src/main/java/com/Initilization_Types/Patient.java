package com.Initilization_Types;

import org.springframework.stereotype.Component;

@Component
public class Patient {
	Patient() {
		System.out.println("Patient visit hospital");
	}
}
