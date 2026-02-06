package com.jwtwebservice;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class HelloController {
	List<Student> students = new ArrayList<Student>(List.of(
			new Student(1, "Shalini", 90),
			new Student(2, "Lavanya", 88)));
	
	@GetMapping("/")
	public String greetMessage(HttpServletRequest request) {
		return "Welcome to Springboot!\n" + request.getSession().getId();
	}
	
	@GetMapping("/getStudents")
	public List<Student> getStudentsList(){
		return students;
	}
	
	@GetMapping("/csrf-token")
	public CsrfToken getCsrfToken(HttpServletRequest request) {
		return (CsrfToken) request.getAttribute("_csrf");
	}
	
	@PostMapping("/addStudents")
	public Student addStudent(@RequestBody Student student) {
		students.add(student);
		return student;
	}
}
