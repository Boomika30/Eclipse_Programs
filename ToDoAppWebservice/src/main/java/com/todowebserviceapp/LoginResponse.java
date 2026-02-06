package com.todowebserviceapp;

public class LoginResponse {
	private int regId;
	private String message;
	
	public LoginResponse() {
		
	}
	
	public LoginResponse(int regId, String message) {
		this.regId = regId;
		this.message = message;
	}
	
	public LoginResponse(int regId) {
		this.regId = regId;
	}
	
	public int getRegId() {
		return regId;
	}
	
	public String getMessage() {
		return message;
	}
	
	public void setRegId(int regId) {
		this.regId = regId;
	}
	
	public void setMessage(String message) {
		this.message = message;
	}
}
