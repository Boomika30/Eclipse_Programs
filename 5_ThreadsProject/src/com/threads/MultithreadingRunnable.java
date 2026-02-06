package com.threads;

// MultiThreading by extending Thread, no class can extend the HostelStudents classes.
//  MultiThreading by implementing Runnable interface, classes can extend the HostelStudents classes.
class Hostel {
	public void hostelFood(String message) {
		System.out.println(message + "Rice, Sambar, Vegetable Fry, Papad");
	}
}

class HostelStudent1 implements Runnable {
	Hostel hostel;
	
	public HostelStudent1(Hostel hostel) {
		this.hostel = hostel;
	}
	
	public void run() {
		hostel.hostelFood("HostelStudent1 eating : ");
	}
}

class HostelStudent2 implements Runnable {
	Hostel hostel;
	
	public HostelStudent2(Hostel hostel) {
		this.hostel = hostel;
	}
	
	public void run() {
		hostel.hostelFood("HostelStudent2 eating : ");
	}
}

class HostelStudent3 implements Runnable {
	Hostel hostel;
	
	public HostelStudent3(Hostel hostel) {
		this.hostel = hostel;
	}
	
	public void run() {
		hostel.hostelFood("HostelStudent3 eating : ");
	}
}

public class MultithreadingRunnable {
	public static void main(String[] args) {
		// shared object
		Hostel hostel = new Hostel();
		// Multiple hostel students sharing the same food which means multiple threads can share the same object
		HostelStudent1 student1 = new HostelStudent1(hostel);
		HostelStudent2 student2 = new HostelStudent2(hostel);
		HostelStudent3 student3 = new HostelStudent3(hostel);
		
		// we can pass the assigned task(run) inside the thread object
		Thread thread1 = new Thread(student1); 
		Thread thread2 = new Thread(student2);
		Thread thread3 = new Thread(student3);
		thread1.start();
		thread2.start();
		thread3.start();
	}
}
