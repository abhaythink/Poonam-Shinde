package com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.student;

@RestController
public class Config_Controller {
	@Autowired
	student s;

	@GetMapping("/getbean")
	public String getbean(@RequestParam int age, @RequestParam String name) {
		return s.getinfo(age, name);
	}

}
