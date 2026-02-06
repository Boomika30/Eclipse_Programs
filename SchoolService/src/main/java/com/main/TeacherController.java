package com.main;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/teacher")
public class TeacherController {
	
	@PostMapping("/addStudent")
	@PreAuthorize("hasRole('TEACHER')")
	public ResponseEntity<String> adminAndTeacherOnlyMethod() {
        return ResponseEntity.ok("Teachers Adds student data.");
	}
}
