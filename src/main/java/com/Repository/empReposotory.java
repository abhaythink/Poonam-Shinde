package com.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Entity.Employee;

public interface empReposotory extends JpaRepository<Employee,Integer>
{

	public List<Employee> findByName(String name);
}
