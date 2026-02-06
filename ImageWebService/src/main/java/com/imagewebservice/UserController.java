package com.imagewebservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
	public ResponseEntity<Void> insertUser(@RequestBody User user){
	
		userService.user_insert_details(user.getUsername(), user.getImageData(), user.getLightValue(), user.getProximityValue(), user.getAccelValue(), user.getLocation(), user.getTemperature());
		return new ResponseEntity<Void>(HttpStatus.CREATED);
	}
}
