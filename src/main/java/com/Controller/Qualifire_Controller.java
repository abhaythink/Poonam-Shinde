package com.Controller;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.Parent_Fule;

@RestController
public class Qualifire_Controller {
	Parent_Fule petrol;
	Parent_Fule disel;

	Qualifire_Controller(@Qualifier("petrol") Parent_Fule p, @Qualifier("disel") Parent_Fule d) {
		this.disel = d;
		this.petrol = p;
	}

	@GetMapping("petrol")
	public String getpetrol() {
		return petrol.fuletType();
	}

	@GetMapping("disel")
	public String getdisel() {
		return disel.fuletType();
	}

}
