package com.diarywebservice;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Diary")
public class Diary {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonProperty("diaryId")
	@Column(name = "Diary_Entry_Id")
	private int diaryId;
	
	@JsonProperty("username")
	@Column(name = "Username")
	private String username;
	
	@JsonProperty("title")
	@Column(name = "Title")
	private String title;
	
	@JsonProperty("description")
	@Column(name = "Description")
	private String description;
	
	@JsonProperty("date_time")
	@Column(name = "Entry_Date_Time")
	private String date_time;
	
	public Diary() {
		
	}

	public Diary(int diaryId, String username, String title, String description, String date_time) {
		this.diaryId = diaryId;
		this.username = username;
		this.title = title;
		this.description = description;
		this.date_time = date_time;
	}

	public int getDiaryId() {
		return diaryId;
	}

	public void setDiaryId(int diaryId) {
		this.diaryId = diaryId;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
}
