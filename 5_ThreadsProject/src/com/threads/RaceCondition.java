package com.threads;
import java.util.concurrent.atomic.AtomicInteger;
//import java.util.concurrent.locks.ReentrantLock;

// Race condition : Occurs when multiple threads access the shared data simultaneously will leads to unpredictable results.
// Solution : synchronized keyword, Lock, Atomic operations.
class Increment implements Runnable {
	// using Atomic operations
	AtomicInteger count = new AtomicInteger(0);
	
	@Override
	public void run() {
		for(int i=0; i<1000; i++) {
			// synchronized keyword used to avoid the race conditions. It allows only one thread to access the synchronized block at a time.
			// this refers to current executing object address. Also we can use Increment.class instead of this keyword.
			//synchronized(this) {
			//	count++;
			//}
			
			// allows only one thread to access the shared resource at a time
			//lock.lock();
			//count++;
			//lock.unlock();
			count.getAndIncrement();
		}
	}
}

public class RaceCondition {
	public static void main(String[] args) {
		// Shared object
		Increment increment = new Increment();
		// thread1
		Thread thread1 = new Thread(increment);
		// thread2
		Thread thread2 = new Thread(increment);
		// thread3
		Thread thread3 = new Thread(increment);
		
		thread1.start();
		thread2.start();
		thread3.start();
		
		try {
			// make the current thread wait until the another thread finishes its execution
			thread1.join();
			thread2.join();
			thread3.join();
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Count: " + increment.count);
	}
}
