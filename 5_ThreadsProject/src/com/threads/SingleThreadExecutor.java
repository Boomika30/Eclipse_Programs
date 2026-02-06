package com.threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// Using executor service, single thread is created and once it finish the task1 and reuses the thread.
class Task1 implements Runnable {
	// final variables are initialized through constructors or at the time of declaration
	// we cannot re initialize the final variable's value;
	final int id;
	
	public Task1(int id) {
		this.id = id;
	}

	@Override
	public void run() {
		System.out.println("Task with id " + id + " is executed by the thread " + Thread.currentThread().getName());
	}
}

public class SingleThreadExecutor {
	public static void main(String[] args) {
		// Tasks should be run sequentially
		ExecutorService service = Executors.newSingleThreadExecutor(); // more efficient
		for(int i=0; i<5; i++) {
			service.execute(new Task1(i));
			// for 5 tasks, 5 threads are created. less efficient
			// Tasks should be run in any order by the JVM.
			//Thread thread = new Thread(new Task1(i));
			//thread.start();
		}
	}
}
