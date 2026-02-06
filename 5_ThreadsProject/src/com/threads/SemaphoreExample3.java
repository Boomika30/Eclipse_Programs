package com.threads;

import java.util.concurrent.Semaphore;

class Resource implements Runnable {
	Semaphore semaphore;
	
	public Resource(Semaphore semaphore) {
		this.semaphore = semaphore;
	}

	@Override
	public void run() {
		try {
			semaphore.acquire();
			System.out.println(Thread.currentThread().getName() + " is working....");
			Thread.sleep(1000);
			System.out.println(Thread.currentThread().getName() + " is finished the work.");
		} catch (InterruptedException e) {
			e.printStackTrace();
		} finally {
			semaphore.release();
		}
	}
}

public class SemaphoreExample3 {
	public static void main(String[] args) {
		Semaphore semaphore = new Semaphore(3);
		Resource resource = new Resource(semaphore);
		
		for (int i = 0; i < 5; i++) {
			Thread thread1 = new Thread(resource);
			thread1.start();
		}
	}	
}
