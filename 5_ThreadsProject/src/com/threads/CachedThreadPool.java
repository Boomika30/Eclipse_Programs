package com.threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// Using cached thread pool executor
class CachedTask implements Runnable {
	final int id ;
	
	public CachedTask(int id) {
		this.id = id;
	}
	
	@Override
	public void run() {
		System.out.println("Task with the id " + id + " is executed by thread " + Thread.currentThread().getName());
	}
}

public class CachedThreadPool {
	public static void main(String[] args) {
		// Thread pool can grow from 0 to Integer.MAX and if one thread is finished is task and it was reused for another task. 
		// If the thread have no tasks for 60 seconds it will be terminated and removed from the cache. 
		// It uses Synchronous queue. It has space for single task.
		// Auto scaling
		ExecutorService service = Executors.newCachedThreadPool();
		for(int i=0; i<1000; i++) {
			service.execute(new CachedTask(i));
		}
	}
}
