package com.helloworld;

import java.util.regex.Pattern;

public class Regex {
	public static void main(String[] args) {
		String name = "Boomika";
		String second_name = "boomika";
		
		String email = "boomika123@gmail.com";
		String second_email = "boomika.123gmailcom";
		
		String password = "boomika@123";
		String second_password = "boomika123";
		
		String phone = "8765432110";
		String second_phone = "5765432110";
		
		boolean matches1 = Pattern.matches("^[A-Z]+[a-z]*$", name);
		boolean matches2 = Pattern.matches("^[A-Z]+[a-z]*$", second_name);
		
		if (matches1) {
			System.out.println(name + " Valid Name");
		}else {
			System.out.println(name + " InValid Name");
		}
		
		if (matches2) {
			System.out.println(second_name + " Valid Name");
		}else {
			System.out.println(second_name + " InValid Name");
		}
		
		System.out.println("**********************************************************************************");
		
		boolean matches3 = Pattern.matches("^[a-zA-Z0-9]+@[a-zA-Z]+[.][a-zA-Z]{2,}$", email);
		boolean matches4 = Pattern.matches("^[a-zA-Z0-9]+@[a-zA-Z]+[.][a-zA-Z]{2,}$", second_email);
		
		if (matches3) {
			System.out.println(email + " Valid Email");
		}else {
			System.out.println(email + " InValid Email");
		}
		
		if (matches4) {
			System.out.println(second_email + " Valid Email");
		}else {
			System.out.println(second_email + " InValid Email");
		}
		
		System.out.println("**********************************************************************************");
		
		boolean matches5 = Pattern.matches("^[a-zA-Z0-9]*[@_.-][a-zA-Z0-9]*$", password);
		boolean matches6 = Pattern.matches("^[a-zA-Z0-9]*[@_.-][a-zA-Z0-9]*$", second_password);
		
		if (matches5) {
			System.out.println(password + " Valid Password");
		}else {
			System.out.println(password + " InValid Password");
		}
		
		if (matches6) {
			System.out.println(second_password + " Valid Password");
		}else {
			System.out.println(second_password + " InValid Password");
		}
		
		System.out.println("**********************************************************************************");
		
		boolean matches7 = Pattern.matches("^[6-9][0-9]{9}$", phone);
		boolean matches8 = Pattern.matches("^[6-9][0-9]{9}$", second_phone);
		
		if (matches7) {
			System.out.println(phone + " Valid Phone");
		}else {
			System.out.println(phone + " InValid Phone");
		}
		
		if (matches8) {
			System.out.println(second_phone + " Valid Phone");
		}else {
			System.out.println(second_phone + " InValid Phone");
		}
		
		System.out.println("**********************************************************************************");
	}
}
