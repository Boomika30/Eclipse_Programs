package com.threadsrevision;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class CakePreparationTask implements Runnable {
	int cake = 0;
	
	public CakePreparationTask(int cake) {
		this.cake = cake;
	}
	
	@Override
	public void run() {
		System.out.println(Thread.currentThread().getName() + " start the process of baking a cake " + cake);
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		System.out.println(Thread.currentThread().getName() + " finished the baking of cake " + cake);
	}
}

public class CreatingPoolOfThreads {
	public static void main(String[] args) {
		ExecutorService service = Executors.newFixedThreadPool(5);
		int noOfCakesToBake = 15;
		
		// baking 15 cakes using 5 threads
		for (int i = 0; i < noOfCakesToBake; i++) {
			service.execute(new CakePreparationTask(i));
		}
	}
}
