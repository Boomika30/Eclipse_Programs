package com.threads;

// Using runnable interface creating a task that is executed by the thread. 
class Task implements Runnable{
	public void run() {
		System.out.println("Hey Hello..." + Thread.currentThread().getName());
	}
}

public class RunnableExample1 {
	public static void main(String[] args) {
		Task task = new Task();
		Thread thread = new Thread(task);
		thread.start();
	}
}
