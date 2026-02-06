package com.main;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.main.JwtUtil;
import com.main.PasswordEncoder;

import jakarta.transaction.Transactional;

@Service
public class UsersService {
	@Autowired
	private UsersRepository usersRepository;
	
	@Autowired
	private LoginRepository loginRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	String username, password, role;
	
	public void insert_user(Users users) {
		username = users.getUsername();
		password = passwordEncoder.hashPassword(users.getPassword());
		role = users.getRole();
		System.out.println("Username: " + username);
		System.out.println("Password: " + password);
		System.out.println("Role: " + role);
		usersRepository.insertUser(username, password, role);
	}
	
	@Transactional
	public String login_user(LoginRequest loginRequest) {
		Integer userId = usersRepository.selectUserId(loginRequest.getUsername());
		System.out.println("userID: " + userId);

		if (userId == null) {
			return null;
		}
		
		String user_password = usersRepository.selectPassword(userId);
		String user_role = usersRepository.selectRole(userId);
		
		System.out.println("password1: " + loginRequest.getPassword());
		System.out.println("password2: " + user_password);
		
		if (user_password != null && passwordEncoder.matches(loginRequest.getPassword(), user_password)) {
			loginRepository.userLogin(userId);
			System.out.println("token: " + JwtUtil.generateToken(loginRequest.getUsername(), user_role));
			return JwtUtil.generateToken(loginRequest.getUsername(), user_role);
		}
		return null;
	}
}
