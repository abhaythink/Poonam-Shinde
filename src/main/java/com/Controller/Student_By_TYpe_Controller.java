package com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.Student_By_Type2;

@RestController
public class Student_By_TYpe_Controller {
	@Autowired
	Student_By_Type2 s2;

	@GetMapping("/ByType")
	public String getinfo() {
		return s2.sinfo(24);
	}
}
