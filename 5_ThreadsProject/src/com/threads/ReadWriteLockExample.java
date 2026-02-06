package com.threads;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

// ReadWriteLock : It is a synchronization mechanism.
// It allows multiple threads to read a shared resource concurrently. 
// But only one thread can write to the resource at a time. 
// At the same time, any one of the lock could be used either read lock or write lock at a time.
class ReadWriteTask {
	ReadWriteLock lock = new ReentrantReadWriteLock();
	int value = 0;
	
	public void readValue() {
		for (int j = 0; j < 3; j++) {
			// Multiple threads are allowed to read at a time
			lock.readLock().lock();
			try {
				System.out.println("Reader " + Thread.currentThread().getName() + " is reads the value " + value);
			} finally {
				lock.readLock().unlock();
			}
		}
	}
	
	public void writeValue() {
		for (int i = 0; i < 3; i++) {
			// only one thread is allowed to write at a time
			lock.writeLock().lock();
			try {
				value++;
				System.out.println("Writer " + Thread.currentThread().getName() + " is writes the value " + value);
			} finally {
				lock.writeLock().unlock();
			}
		}
	}
}

public class ReadWriteLockExample {
	public static void main(String[] args) {
		ReadWriteTask task = new ReadWriteTask();
		
		// Two reading threads are created
		for (int i = 0; i < 2; i++) {
			Thread readerThread = new Thread(new Runnable() {
				
				@Override
				public void run() {
					task.readValue();
				}
			});
			readerThread.start();
		}
		
		// Two writing threads are created
		for (int i = 0; i < 2; i++) {
			Thread writerThread = new Thread(new Runnable() {
				
				@Override
				public void run() {
					task.writeValue();
				}
			});
			writerThread.start();
		}	
	}
}
