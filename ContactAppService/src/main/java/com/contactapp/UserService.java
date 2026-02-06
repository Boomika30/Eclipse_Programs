package com.contactapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
	
	@Autowired
	private ContactUserRepository contactUserRepository;
	
	@Autowired
	private LoginRepository loginRepository;
	
	public void insertUserData(User user) {
		contactUserRepository.insertUser(user.getUsername(), user.getEmail(), user.getPassword());
	}
	
	public String login(LoginUser loginUser) {
		Integer userId = contactUserRepository.selectID(loginUser.getEmail(), loginUser.getPassword());
		System.out.println("email: " + loginUser.getEmail());
		System.out.println("password: " + loginUser.getPassword());
		if (userId == null) {
			System.out.println("Id is null");
			return null;
		}
		loginRepository.loginUser(userId);
		String token = TokenProvider.generateToken(loginUser.getEmail(), loginUser.getPassword());
		return token;
	}
}
