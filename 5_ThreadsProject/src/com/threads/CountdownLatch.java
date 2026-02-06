package com.threads;

import java.util.concurrent.CountDownLatch;

// Countdown latch is used to ensure that all the chefs are finished preparing their dishes before executing that the all dishes are ready to serve.
// Main thread will wait until all the four thread have completed their tasks.
class Chef implements Runnable {
	String chef_name;
	String dish_name;
	CountDownLatch countdownLatch;
	
	public Chef() {
		
	}
	
	public Chef(String chef_name, String dish_name, CountDownLatch countdownLatch) {
		this.chef_name = chef_name;
		this.dish_name = dish_name;
		this.countdownLatch = countdownLatch;
	}
	
	@Override
	public void run() {
		System.out.println(chef_name + " is preparing " + dish_name);
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println(chef_name + " is finished preparing a " + dish_name);
		countdownLatch.countDown();
	}
}

public class CountdownLatch {
	public static void main(String[] args) {
		int count = 4;
		CountDownLatch latch = new CountDownLatch(count);
		Thread thread1 = new Thread(new Chef("Chef Damu", "Biriyani", latch));
		Thread thread2 = new Thread(new Chef("Chef Bhat", "Ghee Rice", latch));
		Thread thread3 = new Thread(new Chef("Chef Koushik", "Pasta", latch));
		Thread thread4 = new Thread(new Chef("Chef Rangarajan", "Sambar Rice", latch));
		
		thread1.start();
		thread2.start();
		thread3.start();
		thread4.start();
		
		try {
			// All the tasks are finished, decremented the latch count to zero.
			latch.await();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("All dishes are ready to serve....");
	}
}
