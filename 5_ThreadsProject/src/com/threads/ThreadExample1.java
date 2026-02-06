package com.threads;

// without using threads, creating a normal class
class A {
	public void display() {
		for(int i = 0; i < 50; i++) {
			System.out.println("Hii!!");
		}
	}
}

class B {
	public void display() {
		for(int i = 0; i < 50; i++) {
			System.out.println("Bye...");
		}
	}
}

public class ThreadExample1 {
	public static void main(String[] args) {
		A a = new A();
		B b = new B();
		
		a.display();
		b.display();
	}
}
