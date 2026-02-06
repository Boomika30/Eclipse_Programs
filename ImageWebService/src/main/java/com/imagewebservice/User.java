package com.imagewebservice;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "USER_TABLE")
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "USER_ID")
	private int userId;
	
	@Column(name = "USERNAME")
	private String username;
	
	@Column(name = "IMAGEDATA")
	private byte[] imageData;
	
	@Column(name = "LIGHTVALUE")
	private float lightValue;
	
	@Column(name = "PROXIMITYVALUE")
	private float proximityValue;
	
	@Column(name = "ACCELVALUE")
	private float accelValue;
	
	@Column(name = "LOCATION")
	private String location;
	
	@Column(name = "TEMPERATURE")
	private float temperature;
	
	public User() {
		
	}
	
	public User(String username, byte[] imageData) {
		this.username = username;
		this.imageData = imageData;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public byte[] getImageData() {
		return imageData;
	}

	public void setImageData(byte[] imageData) {
		this.imageData = imageData;
	}

	public float getLightValue() {
		return lightValue;
	}

	public void setLightValue(float lightValue) {
		this.lightValue = lightValue;
	}

	public float getProximityValue() {
		return proximityValue;
	}

	public void setProximityValue(float proximityValue) {
		this.proximityValue = proximityValue;
	}

	public float getAccelValue() {
		return accelValue;
	}

	public void setAccelValue(float accelValue) {
		this.accelValue = accelValue;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public float getTemperature() {
		return temperature;
	}

	public void setTemperature(float temperature) {
		this.temperature = temperature;
	}
}
