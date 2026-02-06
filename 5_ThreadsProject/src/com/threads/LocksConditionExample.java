package com.threads;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

//Lock is similar to Synchronized blocks but lock is more flexible than sync blocks.
//Condition is the set of rules that was having by the lock.
//It helps us in controlling how the threads interact with the lock.
// Producer
class Producer1 implements Runnable {
	Lock lock;
	Queue<Integer> queue;
	Condition queueNotFull;
	Condition queueNotEmpty;

	public Producer1(Lock lock, Queue<Integer> queue, Condition queueNotFull, Condition queueNotEmpty) {
		this.lock = lock;
		this.queue = queue;
		this.queueNotFull = queueNotFull;
		this.queueNotEmpty = queueNotEmpty;
	}
	
	@Override
	public void run() {
		for (int i = 0; i < 10; i++) {
			lock.lock();
			try {
				// producer waits, if the queue reaches 1
				while (queue.size() == 1) {
					queueNotFull.await();
				}
				queue.offer(i);
				System.out.println("Produced Item : " + i);
				// after adding the item into the queue, the producer thread signifies the consumer thread.
				queueNotEmpty.signal();
			} catch (InterruptedException e) {
				e.printStackTrace();
			} finally {
				lock.unlock();
			}
		}
	}
}

// Consumer
class Consumer1 implements Runnable {
	Lock lock;
	Queue<Integer> queue;
	Condition queueNotFull;
	Condition queueNotEmpty;
	
	public Consumer1(Lock lock, Queue<Integer> queue, Condition queueNotFull, Condition queueNotEmpty) {
		this.lock = lock;
		this.queue = queue;
		this.queueNotFull = queueNotFull;
		this.queueNotEmpty = queueNotEmpty;
	}
	
	@Override
	public void run() {
		for (int i = 0; i < 10; i++) {
			lock.lock();
			try {
				// consumer waits, if the queue is empty
				while (queue.isEmpty()) {
					queueNotEmpty.await();
				}
				System.out.println("Consumed Item : " + queue.poll());
				// after getting the item from the queue, the consumer thread signifies the producer thread.
				queueNotFull.signal();
			} catch (InterruptedException e) {
				e.printStackTrace();
			} finally {
				lock.unlock();
			}
		}
	}
}

public class LocksConditionExample {
	public static void main(String[] args) {
		Lock lock = new ReentrantLock();
		Queue<Integer> queue = new LinkedList<Integer>();
		Condition queueNotFull = lock.newCondition();
		Condition queueNotEmpty = lock.newCondition();
		
		// Creating threads
		Thread producer = new Thread(new Producer1(lock, queue, queueNotFull, queueNotEmpty));
		Thread consumer = new Thread(new Consumer1(lock, queue, queueNotFull, queueNotEmpty));
		
		// start the threads
		producer.start();
		consumer.start();
	}
}
