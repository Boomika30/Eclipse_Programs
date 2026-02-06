package com.helloworld;

public class StaticBlock {
	static String school;
	
	// static block : used to initialize the static variables.
	// Executed by the compiler before the main method.
	static {
		school = "GGHSS";
		System.out.println("********Welcome********");
	}
	
	public static void main(String[] args) {
		System.out.println("Hii! I'm Riya");
		System.out.println("I'm studying in " + school);
	}
}
