package com.employee;

import java.util.*;
import java.sql.*;

public class Delete {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String url = "jdbc:mysql://localhost:3306/EmployeeDB";
		String user = "root";
		String password = "poonam";
		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection con = DriverManager.getConnection(url, user, password);

			System.out.println("Enter Id That you want to delete :");
			int deleteid = sc.nextInt();
			String delQuery = "DELETE FROM Employee Where id=?";
			PreparedStatement pr = con.prepareStatement(delQuery);
			pr.setInt(1, deleteid);

			int rowaffected = pr.executeUpdate();
			if (rowaffected > 0) {
				System.out.println("Sucess___");
			} else {
				System.out.println("something wents wrong___");
			}

			// to see
			ResultSet rs = con.createStatement().executeQuery("SELECT * FROM Employee");
			System.out.println("______New Data_____");
			while (rs.next()) {
				System.out.println(rs.getInt("id") + " | " + rs.getString("name") + " | " + rs.getString("role"));

			}
			con.close();
			sc.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
