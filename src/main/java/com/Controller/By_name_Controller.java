package com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.By_name;

@RestController
public class By_name_Controller {
	@Autowired
	By_name n;

	@GetMapping("by_name/{name}")
	public String getname(@PathVariable String name) {
		return n.getname(name);
	}
}
