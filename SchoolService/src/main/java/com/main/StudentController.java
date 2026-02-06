package com.main;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/student")
public class StudentController {
	
	@GetMapping("/view")
	@PreAuthorize("hasRole('STUDENT')")
	public ResponseEntity<String> adminOnlyMethod() {
        return ResponseEntity.ok("Students view their data.");
	}
}
