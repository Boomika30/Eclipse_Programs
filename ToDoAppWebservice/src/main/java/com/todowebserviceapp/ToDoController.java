package com.todowebserviceapp;

import java.util.List;
import java.util.concurrent.ExecutionException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class ToDoController {
	@Autowired
	private ToDoService toDoService;
	
	@PostMapping("/insert")
	public ResponseEntity<String> insertUserData(@RequestBody User user){
		if (user.getUsername().isEmpty() || user.getEmail().isEmpty() || user.getPassword().isEmpty()) {
			return ResponseEntity.status(400).body("Empty fields. Please fill the required details.");
		}else if (!user.getUsername().matches("^[A-Z]+[a-z]*$")) {
			return ResponseEntity.status(401).body("Username should starts with uppercase");
		}else if (!user.getEmail().matches("^[a-zA-Z0-9]+@[a-zA-Z]+[.][a-zA-Z]{2,}$")) {
			return ResponseEntity.status(402).body("Invalid Email");
		}else if (!user.getPassword().matches("^[a-zA-Z0-9]*[@_.-][a-zA-Z0-9]*$")) {
			return ResponseEntity.status(403).body("Invalid Password. Use any one special character.");
		}else {
			toDoService.insert_user(user);
			return ResponseEntity.status(HttpStatus.CREATED).body("SignUp Successful.");
		}
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> loginUser(@RequestBody LoginUser loginUser){
		int regId = toDoService.login(loginUser.getEmail(), loginUser.getPassword());
		System.out.println("RegID: " + regId);
		return new ResponseEntity<> (new LoginResponse(regId), HttpStatus.OK);
	}
	
	@PostMapping("/insertItem")
	public ResponseEntity<String> insertTask(@RequestBody TaskItem taskItem){
		if (taskItem.getTaskName().isEmpty()) {
			return ResponseEntity.status(400).body("Empty fields. Please fill the required details.");
		}else {
			toDoService.insertTask(taskItem);
			return ResponseEntity.status(HttpStatus.CREATED).body("Inserted Successfully");
		}
	}
	
	@GetMapping("/displayTaskItems")
	public ResponseEntity<List<TaskItem>> displayList(@RequestParam("email") String email) throws InterruptedException, ExecutionException{
		List<TaskItem> tasks = toDoService.displayItems(email);
		return new ResponseEntity<List<TaskItem>>(tasks, HttpStatus.OK);
	}
	
	@DeleteMapping("/deleteTask")
	public ResponseEntity<String> deleteItem(@RequestParam("taskId") int taskId){
		toDoService.deleteTask(taskId);
		return ResponseEntity.status(HttpStatus.OK).body("Deleted");
	}
	
	@PutMapping("/updateTask")
	public ResponseEntity<String> updateItem(@RequestBody TaskItem taskItem){
		toDoService.updateTask(taskItem.getTaskName(), taskItem.getTaskId());
		return ResponseEntity.status(HttpStatus.OK).body("Updated");
	}
	
	
	@GetMapping("/messages")
	public ResponseEntity<String> message(){
		String message = "Successfully Reached...";
		return new ResponseEntity<String>(message, HttpStatus.OK);
	}
}
