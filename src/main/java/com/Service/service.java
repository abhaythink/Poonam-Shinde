package com.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Entity.Employee;
import com.Repository.empReposotory;

@Service
public class service {
	@Autowired
	empReposotory eresp;

	// to save data
	public String add(Employee emp) {
		eresp.save(emp);
		return "Record saved sucesfully___";
	}

	// to get data
	public List<Employee> getdata() {
		return eresp.findAll();
	}

	// find by name
	public List<Employee> getname(String name) {
		return eresp.findByName(name);
	}

	// find by id
	public Employee getdata(int id) {
		return eresp.findById(id).orElse(null);
	}

	// update by id
	public String update(int id, Employee newemp) {
		Employee existing = eresp.findById(id).orElse(null);

		if (existing == null) {
			return "No Data Found___'-'";
		}

		if (newemp.getId() == 0 && newemp.getName() == null && newemp.getRole() == null) {
			return "No data is given for updation____'-'";
		}

		if (newemp.getName() != null) {
			existing.setName(newemp.getName());
		}
		if (newemp.getRole() != null) {
			existing.setRole(newemp.getRole());
		}

		eresp.save(existing);
		return "Record updated sucessfullyy____";
	}

	// for delete
	public String delete(int id) {
		Employee existing = eresp.findById(id).orElse(null);
		if (existing == null) {
			return "No data found___";
		} else {
			eresp.deleteById(id);
			return "Record deleted sucessfully____";
		}
	}

}
