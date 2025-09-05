package com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;

import com.Entity.Employee;
import com.Service.service;

@RestController
public class empController {
	@Autowired
	service s;

	// put
	@PostMapping("/add")
	public String add(@RequestBody Employee emp) {
		return s.add(emp);
	}

	// get
	@GetMapping("/display")
	public List<Employee> getdata() {
		return s.getdata();
	}

	// find by name
	@GetMapping("/findbyname")
	public List<Employee> getname(@RequestParam String name) {
		return s.getname(name);
	}

	// find by id
	@GetMapping("/findbyid")
	public Employee getdata(@RequestParam int id) {
		return s.getdata(id);
	}

	// update
	@PutMapping("/upbyid")
	public String upbyid(@RequestParam int id, @RequestBody Employee newemp) {
		return s.update(id, newemp);
	}

	// delete
	@DeleteMapping("/delbyid")
	public String delbyid(@RequestParam int id) {
		return s.delete(id);
	}
}
