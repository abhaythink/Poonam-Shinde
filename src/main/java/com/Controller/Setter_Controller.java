package com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.Setter2;

@RestController
public class Setter_Controller {
	Setter2 s2;

	@Autowired
	public void SetAge(Setter2 s2) {
		this.s2 = s2;
	}

	@GetMapping("Setter")
	public String display() {
		return s2.age(24);
	}
}
