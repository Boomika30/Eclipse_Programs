package com.threads;

// Thread is a smallest unit of execution in the program.
// It allows multiple tasks to perform simultaneously.
// Now it is not a normal class, it is thread1
class C extends Thread{
	// default run method in the thread class
	public void run() {
		for(int i = 0; i < 50; i++) {
			System.out.println("Hii!!");
		}
	}
}

// thread2
class D extends Thread{
	public void run() {
		for(int i = 0; i < 50; i++) {
			System.out.println("Bye...");
		}
	}
}

public class ThreadExample2 {
	public static void main(String[] args) {
		// creating a thread objects
		// instead of making a thing 
		C c = new C();
		D d = new D();
		
		// start method is used to start a thread
		c.start();
		d.start();
	}
}
