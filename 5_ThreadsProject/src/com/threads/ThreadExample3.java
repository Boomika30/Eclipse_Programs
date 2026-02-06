package com.threads;

// By extending a Thread class, created a user thread
class Thread1 extends Thread {
	
	@Override
	public void run() {
		for(int i = 0; i < 6; i++) {
			System.out.println(Thread.currentThread().getName() + " " + i);
		}
	}
}

// By implementing a Runnable interface, created a user thread
class Thread2 implements Runnable {

	@Override
	public void run() {
		for(int i = 0; i < 6; i++) {
			System.out.println(Thread.currentThread().getName() + " " + i);
		}
	}	
}


public class ThreadExample3 {
	public static void main(String[] args) {
		Thread1 thread1 = new Thread1();
		// thread1.setDaemon(true); this was not executing because the jvm sees for the user threads execution, if all the user threads executed the program will terminated.
		// It should not wait for the daemon thread to execute. It is platform dependent.
		/** Thread thread2 = new Thread(new Runnable() {
			@Override
			public void run() {
				for(int i = 0; i < 6; i++) {
					System.out.println(Thread.currentThread().getName() + " " + i);
				}
			}
		}); This avoids the boiler plate codes like creating a separate class which implements runnable interface**/
		
		Thread thread2 = new Thread(new Thread2());// Create a Thread object then the instance of the custom thread should be passed as parameter.
		thread1.start(); // asynchronous function, the call returns immediately
		thread2.start();
	}
}
