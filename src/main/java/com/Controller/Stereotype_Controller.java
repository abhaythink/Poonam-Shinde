package com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.UsingSterotype;

@RestController
public class Stereotype_Controller {
	@Autowired
	UsingSterotype bean;

	@GetMapping("bean_demo")
	public String getname(@RequestParam String name) {
		return bean.setname(name);
	}

}
