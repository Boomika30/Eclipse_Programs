package com.threads;

public class ThreadExample4 {
	public static void main(String[] args) {
		final int num = 20;
		
		Thread even_thread = new Thread(new Runnable() {
			@Override
			public void run() {
				for(int i=0; i<=num; i++) {
					if (i % 2 == 0) {
						System.out.println("Even number from the even thread: " + i);
						
					}
				}
			}
		});
		
		Thread odd_thread = new Thread(new Runnable() {
			@Override
			public void run() {
				for(int i=0; i<=num; i++) {
					if(i % 2 != 0) {
						System.out.println("Odd number from the odd thread: " + i);
					}
				}
			}
		});
		
		System.out.println("Even thread priority: " + even_thread.getPriority());
		System.out.println("Odd thread priority: " + odd_thread.getPriority());
		even_thread.setPriority(Thread.MAX_PRIORITY); // only we can suggest to the thread scheduler, it only decides the priority, we can't control it.
		
		even_thread.start();
		// by using sleep method also we can only optimize, we can't control it
		try {
			Thread.sleep(10);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		odd_thread.start();
	}
}
