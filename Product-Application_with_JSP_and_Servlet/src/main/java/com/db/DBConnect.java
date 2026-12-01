package com.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnect {

	static Connection conn = null;

	public static Connection getConnection() {

		String url = "jdbc:mysql://localhost:3306/db1";

		try {

			// Load MySQL JDBC Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Establish Connection
			conn = DriverManager.getConnection(url, "root", "rootwdp");

			System.out.println("Database Connected Successfully");

			return conn;

		} catch (SQLException | ClassNotFoundException e) {

			e.printStackTrace();
			return null;
		}
	}
}