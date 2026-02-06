package com.usercrudapp;

import java.util.Collections;
import java.util.Map;
import java.util.regex.Pattern;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {
	@Autowired
	private UserService userService;
	
	@PostMapping("/insert")
	public ResponseEntity<String> insert(@RequestBody User user){
		if (user.getName() == null || user.getAge() == 0 || user.getEmail() == null){
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Fields are empty. Please enter the required details");
        } else if (!Pattern.matches("^[A-Z][a-z]* [A-Z][a-z]*$", user.getName())) {
        	return ResponseEntity.status(HttpStatus.CONFLICT).body("Enter your first and last name and should not use digits");
        } else if (!Pattern.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$", user.getEmail())) {
        	return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Email");
        } else {
        	userService.insertUser(user);
        	return ResponseEntity.status(HttpStatus.CREATED).body("Registered");
        }
	}
	
	@PostMapping("/login")
	public ResponseEntity<Map<String, String>> login(@RequestBody LoginUser loginUser) throws Exception{
		String token = userService.loginUser(loginUser);
		if (token != null) {
			return ResponseEntity.status(HttpStatus.OK).body(Collections.singletonMap("token", token));
		}else {
			return new ResponseEntity<Map<String,String>>(HttpStatus.UNAUTHORIZED);
		}
	}
	
	// for checking purpose
	@GetMapping("/messages")
    public ResponseEntity<String> getMessage(){
        String message = "Reached Successfully....";
        return new ResponseEntity<>(message, HttpStatus.OK);
    }
}

