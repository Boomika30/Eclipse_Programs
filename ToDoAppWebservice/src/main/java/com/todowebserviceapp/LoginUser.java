package com.todowebserviceapp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "LOGINUSER")
public class LoginUser {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "LOGIN_ID")
	private int loginId;
	
	@Column(name = "USER_ID")
	private int userId;
	
	@Column(name = "LOGGEDINDT")
	private String loggedInDt;
	
	@Column(name = "LOGGEDOUTDT")
	private String loggedOutDt;
	
	String email;
	String password;
	
	public LoginUser() {
		
	}
	
	public LoginUser(String email, String password) {
		this.email = email;
		this.password = password;
	}
	
	public LoginUser(int userId) {
		this.userId = userId;
	}

	public int getLoginId() {
		return loginId;
	}

	public void setLoginId(int loginId) {
		this.loginId = loginId;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getLoggedInDt() {
		return loggedInDt;
	}

	public void setLoggedInDt(String loggedInDt) {
		this.loggedInDt = loggedInDt;
	}

	public String getLoggedOutDt() {
		return loggedOutDt;
	}

	public void setLoggedOutDt(String loggedOutDt) {
		this.loggedOutDt = loggedOutDt;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}
