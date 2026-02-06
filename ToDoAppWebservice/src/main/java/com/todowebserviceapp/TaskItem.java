package com.todowebserviceapp;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "TASKITEM")
public class TaskItem {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "TASK_ID")
	private int taskId;
	
	@Column(name = "EMAIL")
	private String email;
	
	@Column(name = "TASKNAME")
	private String taskName;
	
	@Column(name = "TASKDT")
	@JsonProperty("date_time")
	private String taskDt;
	
	public TaskItem() {
		
	}
	
	public TaskItem(int taskId, String email, String taskName, String taskDt) {
		this.taskId = taskId;
		this.email = email;
		this.taskName = taskName;
		this.taskDt = taskDt;
	}

	public int getTaskId() {
		return taskId;
	}

	public void setTaskId(int taskId) {
		this.taskId = taskId;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTaskName() {
		return taskName;
	}

	public void setTaskName(String taskName) {
		this.taskName = taskName;
	}

	public String getTaskDt() {
		return taskDt;
	}

	public void setTaskDt(String taskDt) {
		this.taskDt = taskDt;
	}
}
