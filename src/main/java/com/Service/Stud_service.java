package com.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.Entity.Transactionall;
import com.repository.stud_repository;

import jakarta.transaction.Transactional;

@Service
public class Stud_service {
	@Autowired
	stud_repository sresp;

	@Transactional // Spring Transactional
	public String save(Transactionall t) {
		// Validate before saving
		if (t.getMarks() < 0) {
			throw new RuntimeException("Marks cannot be negative ");
		}

		sresp.save(t); // Save only if valid
		return "Record added successfully";
	}
}
