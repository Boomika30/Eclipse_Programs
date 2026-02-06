package com.threads;

import java.util.concurrent.CountDownLatch;

// Using Countdown latch
class Countdown implements Runnable {
	CountDownLatch latch;
	
	public Countdown(CountDownLatch latch) {
		this.latch = latch;
	}

	@Override
	public void run() {
		System.out.println(Thread.currentThread().getName() + " is working....");
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println(Thread.currentThread().getName() + " is finished is work");
		latch.countDown();
		System.out.println("Countdown : " + latch.getCount());
	}
}


public class CountdownLatchExample {
	public static void main(String[] args) {
		int numberOfThreads = 4;
		CountDownLatch latch = new CountDownLatch(numberOfThreads);
		for (int i = 0; i < numberOfThreads; i++) {
			new Thread(new Countdown(latch)).start();
		}
		
		try {
			latch.await();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("All are finished their work.......");
	}
}
