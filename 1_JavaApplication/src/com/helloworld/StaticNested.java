package com.helloworld;

/**public static class StaticClass { // Error
	// Not allowed in java. Only static nested classes are allowed
	public static void main(String[] args) {
		System.out.println("Welcome!!");
	}
} **/

// how to use static with the class
public class StaticNested {
	
	// static nested class - this class cannot able to access the non static members of the outer class
	public static class Dog{
		// both static and non static fields and methods are allowed
		String name;
		static String sound;
		
		static {
			sound = "Bow Bow...";
		}
		
		void makeSoundDog() {
			introOuter(); // static method of the outer class can be accessed by the nested static class
			// makeSoundOuter(); // non static method of the outer class cannot be accessed by the static nested class.
			System.out.println(sound + " by " + name);
		}
		
		static void introDog() {
			System.out.println("I'm a animal.");
		}
	}
	
	// inner class 
	public class Parrot{
		// both static and non static fields and methods are allowed
		String name;
		static String sound;
	
		static {
			sound = "Keech Keech...";
		}
		
		void makeSoundParrot() {
			introOuter();
			makeSoundOuter();
			System.out.println(sound + " by " + name);
		}
		
		static void introParrot() {
			introOuter();
			// makeSoundOuter(); non static method not allowed in the static method
			System.out.println("I'm a bird.");
		}
	}
	
	// outer class's non static method
	void makeSoundOuter() {
		System.out.println("Outer class - non static method");
	}
	
	// outer class's static method
	static void introOuter() {
		System.out.println("Outer class - static method");
	}
}
