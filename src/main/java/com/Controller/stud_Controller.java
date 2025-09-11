package com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.Transactionall;
import com.Service.Stud_service;

@RestController
public class stud_Controller {
	@Autowired
	Stud_service service;

	@PostMapping("/save")
	public String save(@RequestBody Transactionall t) {
		try {
			service.save(t);
			return "Student saved successfully!";
		} catch (Exception e) {
			return "Transaction rolled back: " + e.getMessage();
		}

	}
}
