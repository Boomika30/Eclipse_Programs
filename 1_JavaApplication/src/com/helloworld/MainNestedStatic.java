package com.helloworld;

public class MainNestedStatic {
	public static void main(String[] args) {
		// creating an instance for nested static class
		StaticNested.Dog animal = new StaticNested.Dog();
		StaticNested.Dog.introDog(); // static method of nested static class
		animal.name = "Dog";
		animal.makeSoundDog(); // non static method of nested static class
		
		// creating an instance for outer class
		StaticNested nested = new StaticNested();
		// creating object using inner class parrot
		StaticNested.Parrot bird = nested.new Parrot();
		StaticNested.Parrot.introParrot(); // static method of inner class
		bird.name = "Parrot";
		bird.makeSoundParrot(); // non static method of inner class
	}
}