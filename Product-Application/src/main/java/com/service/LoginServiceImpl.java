package com.service;

import com.dao.LoginDao;
import com.dao.LoginDaoImpl;
import com.model.User;

public class LoginServiceImpl implements LoginService {

	private LoginDao ldao;

	public LoginServiceImpl() {
		ldao = new LoginDaoImpl();
	}

	@Override
	public User validateUser(String username, String password) {

		return ldao.authenticateUser(username, password);

	}
}
