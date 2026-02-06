package com.helloworld;

// without using static variable 
public class Student {
	String name;
	String course;
	String college;
	
	public static void main(String[] args) {
		// creating an instance of the class
		Student student1 = new Student();
		Student student2 = new Student();
		
		// assigning values to the variables using instance of the class
		student1.name = "Boomika";
		student1.course = "BE-ECE";
		student1.college = "SBCEC";
		
		student2.name = "Monisha";
		student2.course = "BE-CSE";
		student2.college = "SBCEC";
		
		System.out.println(student1.name + " " + student1.course + " " + student1.college);
		System.out.println(student2.name + " " + student2.course + " " + student2.college);
	}
}
