package com.main;

import java.util.Collections;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UsersController {
	@Autowired
	private UsersService usersService;
	
	@PostMapping("/insertUser")
	public ResponseEntity<String> insertedUser(@RequestBody Users users){
		usersService.insert_user(users);
		return ResponseEntity.status(HttpStatus.CREATED).body("Registered Successfully");
	}
	
	@PostMapping("/loginUser")
	public ResponseEntity<Map<String, String>> loginUsers(@RequestBody LoginRequest loginRequest){
		String token = usersService.login_user(loginRequest);
		if (token == null) {
			return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
		}
		return ResponseEntity.status(HttpStatus.OK).body(Collections.singletonMap("token", token));
	}
	
	@GetMapping("/messages")
    public ResponseEntity<String> message() {
        return ResponseEntity.ok("Successfully Reached...");
    }

}
