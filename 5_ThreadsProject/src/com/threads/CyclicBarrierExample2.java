package com.threads;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

// Cyclic Barrier : Threads can wait for another threads until a set of operations being performed. 
class TourTask implements Runnable {
	private static int tourPlaces = 3;
	private int frds;
	CyclicBarrier barrier;
	
	public TourTask(CyclicBarrier barrier, int frds) {
		this.barrier = barrier;
		this.frds = frds;
	}
	
	@Override
	public void run() {
		for (int i = 1; i <= tourPlaces; i++) {
			System.out.println("Friend " + frds + " start the travel...");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
			System.out.println("Friend " + frds + " arrived to place " + i);
			try {
				barrier.await();
			} catch (InterruptedException | BrokenBarrierException e) {
				e.printStackTrace();
			}
		}
	}
}

public class CyclicBarrierExample2 {
	private static int numOfFrds = 6;
	
	public static void main(String[] args) {
		CyclicBarrier barrier = new CyclicBarrier(numOfFrds, new Runnable() {
			@Override
			public void run() {
				System.out.println("Taking photos, Eating food and Enjoying the place.....");
			}
		});
		
		for (int i = 1; i <= numOfFrds; i++) {
			new Thread(new TourTask(barrier, i)).start();
		}
	}
}
