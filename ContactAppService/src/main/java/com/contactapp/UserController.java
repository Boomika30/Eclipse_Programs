package com.contactapp;

import java.util.Collections;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
	@Autowired
	private UserService userService;
	
	@PostMapping("/register")
	public ResponseEntity<String> insertUser(@RequestBody User user){
		userService.insertUserData(user);
		return ResponseEntity.status(HttpStatus.CREATED).body("Registered Successfully");
	}
	
	@PostMapping("/login")
	public ResponseEntity<Map<String, String>> loginUser(@RequestBody LoginUser loginUser){
		String token = userService.login(loginUser);
		if (token != null) {
			return ResponseEntity.status(HttpStatus.OK).body(Collections.singletonMap("token", token));
		}
		return new ResponseEntity<Map<String,String>>(HttpStatus.UNAUTHORIZED);
	}
}
