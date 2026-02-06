package com.threads;

import java.util.concurrent.locks.ReentrantLock;

// ReentrantLock : Concrete implementation class of Lock Interface.
// It allows a thread to acquire the same lock multiple times.
// held count - How many times the lock is acquired by the same thread, the count will be incremented. The thread release the lock the same number of times it has acquires it,
// the count will be decremented.
class ReentrantTask implements Runnable {
	ReentrantLock lock; 
	int data; 
	
	public ReentrantTask(ReentrantLock lock, int data) {
		this.lock = lock;
		this.data = data;
	}
	
	@Override
	public void run() {
		for (int i = 0; i < 10; i++) {
			// Thread1 holds a lock
			lock.lock();
			try {
				// increment the data
				data++;
				System.out.println("Method A data: " + data);
				// call the methodB which also holds the same lock.
				methodB();
			} finally {
				lock.unlock();
			}	
		}
	}
	
	private void methodB() {
		// Same thread holds the lock again without blocking itself.
		lock.lock();
		try {
			// decrement data
			data--;
			System.out.println("Method B data: " + data);
		} finally {
			lock.unlock();
		}
	}
}

public class ReentrantLockExample {
	static ReentrantLock lock = new ReentrantLock();
	static int data = 0;
	
	public static void main(String[] args) {
		Thread thread1 = new Thread(new ReentrantTask(lock, data));
		thread1.start();
	}
}
