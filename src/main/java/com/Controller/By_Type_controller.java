package com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.By_Type;

@RestController
public class By_Type_controller {
	@Autowired
	By_Type bt;

	@GetMapping("/by_type")
	public String getname(@RequestParam String name) {
		return bt.disp(name);
	}

}
