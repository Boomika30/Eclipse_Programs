package com.threads;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

// Using cyclic barrier 
class Barrier implements Runnable {
	CyclicBarrier barrier;
	
	public Barrier() {
		
	}
	
	public Barrier(CyclicBarrier barrier) {
		this.barrier = barrier;
	}
	
	@Override
	public void run() {
		for (int i = 0; i < 2; i++) {
			System.out.println(Thread.currentThread().getName() + " is working.....");
			try {
				Thread.sleep(4000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
			System.out.println(Thread.currentThread().getName() + " is reached the barrier....");
			try {
				// barrier resets automatically after all the threads arrive.
				barrier.await();
			} catch (InterruptedException | BrokenBarrierException e) {
				e.printStackTrace();
			}
		}
	}
}

public class CyclicBarrierExample {
	public static void main(String[] args) {
		int numberOfThreads = 4;
		CyclicBarrier cyclicBarrier = new CyclicBarrier(numberOfThreads, new Runnable() {
			
			@Override
			public void run() {
				System.out.println("All the the threads reached the barrier, continuing the execution...");
			}
		});
		
		for (int i = 0; i < numberOfThreads; i++) {
			new Thread(new Barrier(cyclicBarrier)).start();
		}
	}
}
