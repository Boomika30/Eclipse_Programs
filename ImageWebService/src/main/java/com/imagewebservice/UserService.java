package com.imagewebservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
	@Autowired
	private UserRepository userRepository;
	
	public void user_insert_details(String username, byte[] imageData, float lightValue, float proximityValue, float accelValue, String location, float temperature) {
		userRepository.insertDetails(username, imageData, lightValue, proximityValue, accelValue, location, temperature);
	}
}
