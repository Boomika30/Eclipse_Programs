package com.usercrudapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private LoginRepository loginRepository;
	
	public void insertUser(User user) {
		System.out.println("Username: " + user.getName());
		System.out.println("Age: " + user.getAge());
		System.out.println("Email: " + user.getEmail());
		userRepository.signUp(user.getName(), user.getAge(), user.getEmail());
	}	
	
	public String loginUser(LoginUser loginUser) throws Exception {
		int userId = userRepository.selectUserId(loginUser.getUsername(), loginUser.getEmail());
		System.out.println("UserId: " + userId);
		if(userId != 0) {
			loginRepository.loginUser(userId);
			String token = TokenProvider.generateToken(loginUser.getUsername(), loginUser.getEmail());
			System.out.println("Token: " + token);
			return token;
		}
		return null;
	}
}
