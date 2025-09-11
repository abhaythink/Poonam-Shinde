package com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.Student;
import com.Repository.StudentRepository;

@RestController
public class StudentController {
	@Autowired
	StudentRepository sresp;

	@PostMapping("/add")
	public String add(@RequestBody Student s) {
		sresp.insert(s);
		return "Data Added sucessfully__!";
	}

	@DeleteMapping("/delete")
	public String delete(@RequestParam int roll) {
		sresp.delete(roll);
		return "Data deleted sucessfully__!";
	}

	@GetMapping("/findbyid")
	public Student findbyid(@RequestParam int roll) {
		return sresp.findbyid(roll);
	}

}
