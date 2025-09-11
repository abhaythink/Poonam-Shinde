package com.Repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.Entity.Student;
import java.util.*;

@Repository
public class StudentRepository {
	@Autowired
	private JdbcTemplate springjdbc;

	private static String INSERT_QUERY = """
			insert into student (roll, name,course) values (?,?,?);
			""";

	private static String DELETE_QUERY = """
			delete from student where roll=?
			""";

	private static String SELECT_QUERY = """
			select * from student where roll=?
			""";

	private static String FIND_BY_NAME = """
			select * from student where name=?
			""";

	public void insert(Student student) {
		springjdbc.update(INSERT_QUERY, student.getRoll(), student.getName(), student.getCourse());
	}

	public void delete(int roll) {
		springjdbc.update(DELETE_QUERY, roll);
	}

	public Student findbyid(int roll) {
		try {
			return springjdbc.queryForObject(SELECT_QUERY,
					(rs, rowNum) -> new Student(rs.getInt("roll"), rs.getString("name"), rs.getString("course")), roll);
		} catch (Exception e) {
			return null; // or throw custom exception
		}
	}

	public List<Student> findbyname(String name) {
		try {
			return springjdbc.query(FIND_BY_NAME,
					(rs, rownum) -> new Student(rs.getInt("roll"), rs.getString("name"), rs.getString("course")), name);
		} catch (Exception e) {
			e.printStackTrace();
//			return new ArrayList<>();
			return null;
		}
	}

}
