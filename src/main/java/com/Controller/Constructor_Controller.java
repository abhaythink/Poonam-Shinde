package com.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.UsingConstructor2;

@RestController
public class Constructor_Controller {

	UsingConstructor2 c;

	Constructor_Controller(UsingConstructor2 c) {
		this.c = c;
	}

	@GetMapping("/Constructor")
	public String getinfo() {
		return c.run();
	}

}
