package com.employee;

import java.util.*;
import java.sql.*;

public class Update {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		String url = "jdbc:mysql://localhost:3306/EmployeeDB";
		String user = "root";
		String password = "poonam";
		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection con = DriverManager.getConnection(url, user, password);

			// to take id
			System.out.println("Enter new id :");
			int id = sc.nextInt();
			sc.nextLine();

			// to take new value
			System.out.println("Enter new name :");
			String newName = sc.nextLine();

			String updateQuery = "UPDATE  Employee SET name=? WHERE id=?";
			PreparedStatement ps = con.prepareStatement(updateQuery);
			ps.setString(1, newName);
			ps.setInt(2, id);

			int rowaffected = ps.executeUpdate();
			if (rowaffected > 0) {
				System.out.println("Sucess...");
			} else {
				System.out.println("fail..");
			}

			ResultSet rs = con.createStatement().executeQuery("SELECT * FROM Employee");
			System.out.println("\nUpdated Employee List :");
			while (rs.next()) {
				System.out.println(rs.getInt("id") + " | " + rs.getString("name") + " | " + rs.getString("role"));

			}
			sc.close();
			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
