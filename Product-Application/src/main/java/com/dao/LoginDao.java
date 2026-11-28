package com.dao;

import com.model.User;

public interface LoginDao {

	User authenticateUser(String username, String password);

}
