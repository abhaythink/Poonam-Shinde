package com.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.Student;

import java.util.*;

@RestController
public class Student_Controller {
	List<Student> slist = new ArrayList<>();

	Student_Controller() {
		Student s = new Student(1, "Poonam", "Java");
		slist.add(s);
	}

	// to get data from list
	@GetMapping("/getdata")
	public List<Student> getdata() {
		return slist;
	}

	// to add data into list
	@PostMapping("/add")
	public String add(@RequestBody Student s) {
		slist.add(s);
		return "Record Added sucessfully___";
	}

	// to add list of records in list
	@PostMapping("/addlist")
	public String addlist(@RequestBody List<Student> newstud) {
		slist.addAll(newstud);
		return "Records Added Sucessfully___";
	}

	// to find by id
	@GetMapping("/findbyid")
	public Student fidnbyid(@RequestParam int id) {
		for (Student s : slist) {
			if (s.getId() == id) {
				return s;
			}
		}
		return null;
	}

	@GetMapping("/findbyname")
	public List<Student> findbyname(@RequestParam String name) {
		List<Student> result = new ArrayList<>();
		for (Student s : slist) {
			if (s.getName().equalsIgnoreCase(name)) {
				result.add(s);
				return result;
			}
		}
		return null;
	}

	// delete by id
	@DeleteMapping("/delbyroll")
	public String delbyid(@RequestParam int id) {
		for (Student S : slist) {
			if (S.getId() == id) {
				slist.remove(S);
				return "Record deleted sucessfulyyy....";
			}
		}
		return "Record not found";
	}

	@PutMapping("/update")
	public String update(@RequestParam int id, @RequestBody Student s) {
		Student existing = new Student();
		for (Student S : slist) {
			if (S.getId() == id) {
				existing = S;
			}
		}

		if (existing.getName() == null && existing.getCourse() == null) {
			return "data not found";
		}

		if (s.getId() == 0 && s.getName() == null && s.getCourse() == null) {
			return "not data is provided for updation___";
		}

		if (s.getName() != null) {
			existing.setName(s.getName());
		}
		if (s.getCourse() != null) {
			existing.setCourse(s.getCourse());
		}

		return "updated Sucesfullyy...";
	}

}
