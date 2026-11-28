package com.service;

import com.model.User;

public interface LoginService {

	User validateUser(String username, String password);
	
}
