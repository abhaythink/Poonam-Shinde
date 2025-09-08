package com.Initilization_Types;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class Laztinitilization_class {
	Patient p;

	Laztinitilization_class(@Lazy Patient p) {
		this.p = p;
		System.out.println("Hospital admit the patient egarly...");
	}
	 public void admitPatient() {
	        System.out.println("Now admitting patient...");
	        System.out.println(p);  // 👈 accessing patient forces initialization
	    }
	
}

