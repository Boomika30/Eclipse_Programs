package com.threads;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

// Using Blocking queue, avoid manual synchronization
class Producer implements Runnable{
	BlockingQueue<Integer> queue;
	
	public Producer(BlockingQueue<Integer> queue) {
		this.queue = queue;
	}
	
	@Override
	public void run() {
		for (int i = 0; i < 10; i++) {
			try {
				// Blocks if queue is full, wait until the space is available
				queue.put(i);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println("Produced Element: " + i);
		}
	}
}

class Consumer implements Runnable{
	BlockingQueue<Integer> queue;
	
	public Consumer(BlockingQueue<Integer> queue) {
		this.queue = queue;
	}
	
	@Override
	public void run() {
		while(true) {
			try {
				// Blocks if queue is empty, wait until the element is available
				int element = queue.take();
				System.out.println("Consumed Element: " + element);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}

public class BlockingQueueExample {
	public static void main(String[] args) {
		// Implementing a fixed size array queue
		BlockingQueue<Integer> queue = new ArrayBlockingQueue<Integer>(10);
		
		Thread producer = new Thread(new Producer(queue));
		Thread consumer = new Thread(new Consumer(queue));
		
		producer.start();
		consumer.start();
	}
}
