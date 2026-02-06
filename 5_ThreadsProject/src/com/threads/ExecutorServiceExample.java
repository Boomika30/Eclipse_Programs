package com.threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// CPU intensive tasks : Operations that demand more power from the CPU such as calculations, image and data processing.
class Example implements Runnable {
	
	@Override
	public void run() {
		System.out.println("The cpu intensive tasks done by " + Thread.currentThread().getName());
	}
	
}
public class ExecutorServiceExample {
	public static void main(String[] args) {
		int cores = Runtime.getRuntime().availableProcessors();
		// Too many threads will cause context switching and reducing efficiency. (instead of cpu cores we mentioned 20 or 30 threads.)
		// context switching : it happens when multiple tasks need CPU time. CPU switches from one process to another.
		ExecutorService service = Executors.newFixedThreadPool(cores);
		System.out.println("No. of cores depends on my machine: " + cores);
		
		for (int i = 0; i < 30; i++) {
			service.execute(new Example());
		}
	}
}
