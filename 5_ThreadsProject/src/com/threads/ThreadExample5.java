package com.threads;

public class ThreadExample5 {
	public static void main(String[] args) {
		System.out.println("Main thread started.....");
		
		Thread thread1 = new Thread(new Runnable() {
			public void run() {
				for(int i=0; i<=5; i++) {
					System.out.println("Thread1 output: " + i);
				}
			}
		});
		
		Thread thread2 = new Thread(new Runnable() {
			public void run() {
				for(int i=0; i<=10; i++) {
					System.out.println("Thread2 output: " + i);
				}
			}
		});
		
		Thread thread3 = new Thread(new Runnable() {
			public void run() {
				for(int i=0; i<=20; i++) {
					System.out.println("Thread3 output: " + i);
				}
			}
		});
		
		thread1.start();
		thread2.start();
		thread3.start();
		
		// A thread calls join() on another thread, the calling thread will pause the execution until the target thread has finished its execution
		try {
			thread2.join();
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
		
		System.out.println("Main thread exiting....");
	}
}
