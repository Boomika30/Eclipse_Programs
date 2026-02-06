package com.helloworld;

public class StaticMethod {
	static int evenNumber;
	int naturalNumber;
	
	// static method can only access/modify static variables.
	static void increment() {
		evenNumber = evenNumber + 2;
		System.out.println(evenNumber);
		// naturalNumber = naturalNumber + 1; // Compilation Error: Cannot make a static reference to the non-static field naturalNumber.
	}
	
	public static void main(String[] args) {
		// without creating an instance of the class we can call the static method.
		increment(); // 2
		increment(); // 4
		increment(); // 6
		StaticMethod.increment(); // 8 using class name also we can call the static method.
	}
}
