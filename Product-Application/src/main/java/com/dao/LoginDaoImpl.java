package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.db.DBConnect;
import com.model.User;

public class LoginDaoImpl implements LoginDao {

	static Connection conn;

	static {
		conn = DBConnect.getConnection();
	}

	@Override
	public User authenticateUser(String username, String password) {

		String query = "Select * from user where uname = ? and passwd = ?";

		try {

			PreparedStatement pst = conn.prepareStatement(query);
			pst.setString(1, username);
			pst.setString(2, password);

			ResultSet rs = pst.executeQuery();

			if (rs.next()) {
				return new User(rs.getString(1), rs.getString(2));
			}

		} catch (Exception e) {
			// TODO: handle exception
		}

		return null;
	}
}
