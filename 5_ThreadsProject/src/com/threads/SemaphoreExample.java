package com.threads;

import java.util.concurrent.Semaphore;

// Semaphore maintains a set of permits.
public class SemaphoreExample {
	public static void main(String[] args) {
		// Totally we have 4 permits
		Semaphore semaphore = new Semaphore(4);
		try {
			// acquiring 3 permits
			semaphore.acquire();
			semaphore.acquire(2);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		// releasing 1 permit
		semaphore.release();
		System.out.println("Available permits: " + semaphore.availablePermits());
	}
}
