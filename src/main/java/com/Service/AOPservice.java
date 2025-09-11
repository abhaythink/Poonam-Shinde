package com.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import com.Entity.AOP;
import com.Repository.AOPrepository;

@Service
public class AOPservice {
	@Autowired
	AOPrepository aop;

	public String save(AOP a) {
		aop.save(a);
		return "Student added___";
	}

	public List<AOP> getall() {
		return aop.findAll();
	}

}
