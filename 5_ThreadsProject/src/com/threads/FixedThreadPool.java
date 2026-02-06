package com.threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// Using Fixed Thread pool

class Tasks implements Runnable {
	final int id;
	
	public Tasks(int id) {
		this.id = id;
	}
	
	@Override
	public void run() {
		System.out.println("Task with id " + id + " is executed by thread " + Thread.currentThread().getName());
	}
}

public class FixedThreadPool {
	public static void main(String[] args) {
		// Two threads are used to execute 5 tasks
		ExecutorService service = Executors.newFixedThreadPool(3);
		// 10 tasks executed by 3 threads
		for(int i=0; i<10; i++) {
			service.execute(new Tasks(i));
		}
	}
}
