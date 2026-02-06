package com.todowebserviceapp;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ToDoService {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private LoginUserRepository loginUserRepository;
	
	@Autowired
	private TaskItemRepository taskItemRepository;
	
	public void insert_user(User user) {
		userRepository.insertUser(user.getUsername(), user.getEmail(), user.getPassword());
	}
	
	public int login(String email, String password) {
        int regId = userRepository.selectRegId(email, password);
        System.out.println("RegID: " + regId);
        loginUserRepository.insertLogin(regId);
        return regId;
    }
	

	public void insertTask(TaskItem taskItem) {
		taskItemRepository.insertTask(taskItem.getEmail(), taskItem.getTaskName());
	}
	
	@Transactional
	public List<TaskItem> displayItems(String email){
		List<Object[]> items = taskItemRepository.displayList(email);
		List<TaskItem> taskItems = new ArrayList<TaskItem>();
		
		for (Object[] taskItem : items) {
			int taskId = (int) taskItem[0];
			String email1 = (String) taskItem[1];
			String taskName = (String) taskItem[2];
			String taskDt = (String) taskItem[3];
			
			taskItems.add(new TaskItem(taskId, email1, taskName, taskDt));
		}
		return taskItems;
	}
	
	public void deleteTask(int taskId) {
		taskItemRepository.deleteTask(taskId);
	}
	
	public void updateTask(String taskName, int taskId) {
		taskItemRepository.updateTask(taskName, taskId);
	}
}
