package com.threads;

// MultiThreading - by extending thread class, no class can extend the Customer classes.
class Customer1 extends Thread{
	public void run() {
		System.out.println("Customer1 : I want Pizza");
	}
}

class Customer2 extends Thread{
	public void run() {
		System.out.println("Customer2 : I want Burger");
	}
}

class Customer3 extends Thread{
	public void run() {
		System.out.println("Customer3: I want Pasta");
	}
}

public class MultithreadingExample {
	public static void main(String[] args) {
		// Each customer has their own order which means each thread works independently
		Customer1 customer1 = new Customer1();
		Customer2 customer2 = new Customer2();
		Customer3 customer3 = new Customer3();
		
		customer1.start();
		customer2.start();
		customer3.start();
		
	}
}
