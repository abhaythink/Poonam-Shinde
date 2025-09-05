package com.employee;

import java.util.*;
import java.sql.*;

public class EmployeeJDBCExample {
	public static void main(String[] args) {
//database connection details
		String url = "jdbc:mysql://localhost:3306/EmployeeDB";
		String user = "root";
		String password = "poonam";
		try {
			// load JDBC driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// To create connection
			Connection con = DriverManager.getConnection(url, user, password);
			System.out.println("Connected to database sucessfully_____'-'");

			// To take input from user
			Scanner sc = new Scanner(System.in);

			// to get name
			System.out.println("Enter Employee Name :");
			String name = sc.nextLine();

			// to get age
			System.out.println("Enter Employee Age :");
			int age = sc.nextInt();
			sc.nextLine();// consume leftover newline

			// to get role
			System.out.println("Enter Employee Role :");
			String role = sc.nextLine();

			// Insert data in database
			String insertQuery = "INSERT INTO Employee(name,age,role) VALUES(? ,?,?)";
			PreparedStatement ps = con.prepareStatement(insertQuery);
			ps.setString(1, name);
			ps.setInt(2, age);
			ps.setString(3, role);
			ps.executeUpdate();

			System.out.println("Employee data added sucesfulyy____'-'");

			// to fetch data from database
			ResultSet rs = con.createStatement().executeQuery("SELECT * FROM Employee");
			System.out.println("\nEmployee list:-");
			while (rs.next()) {
				System.out.println(rs.getInt("id") + " | " + rs.getString("name") + " | " + rs.getInt("age") + " | "
						+ rs.getString("role"));
			}

			// to update data
			sc.close();
			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
