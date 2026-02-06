package com.helloworld;

// Uses of static variables
public class Employee {
	String name;
	String job;
	static String company; // static String company = "RC"; we can also assign value like this, so we don't need to declare again when creating an instance.
	
	public static void main(String[] args) {
		Employee employee1 = new Employee();
		Employee employee2 = new Employee();
		
		employee1.name = "Deepa";
		employee1.job = "Java Developer"; 
		// employee1.company = "RC"; // once we assign the value for the static variable, we don't need to initialize for all the objects because it is shared for all the objects.
	    Employee.company = "RC"; // we can access the static variables using class name, this was the good practice
		// company = "RE"; // we can use like this also
		
		employee2.name = "Dhivya";
		employee2.job = "Android Developer";
		// employee2.company = "RE"; so the value for the company is RE in other parts of the code where it is declared.
		// Changing the value of the static variable anywhere, it will overrides the value assigned previously in other parts of the code where it is declared.
		
		System.out.println(employee1.name + " " + employee1.job + " " + Employee.company);
		System.out.println(employee2.name + " " + employee2.job + " " + Employee.company);
		
		// Main purpose of static variable : To save memory, variable is created once, memory is allocated only once.
		
	}
}
