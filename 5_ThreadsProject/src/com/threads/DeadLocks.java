package com.threads;

//Dead Locks - multiple threads waiting for each other indefinitely to release the resources
public class DeadLocks {
	// Shared resources
	static final Object resource1 = new Object();
	static final Object resource2 = new Object();
	
	public static void main(String[] args) {
		Thread thread1 = prepareThread1();
		Thread thread2 = prepareThread2();
		
		thread1.start();
		thread2.start();
	}

	private static Thread prepareThread1() {
		return new Thread(new Runnable() {
			public void run() {
				System.out.println("Thread1 trying to acquire the lock on Resource1");
				
				synchronized(resource1) {
					System.out.println("Thread1 locked resource1");
					System.out.println("Thread1 processing on resource1 before requesting lock on resource2");
					try {
						Thread.sleep(5000);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
					
					System.out.println("Thread1 trying to acquire the lock on Resource2");
					synchronized(resource2) {
						System.out.println("Thread1 locked resource2");
						System.out.println("Thread1 processing on resource2");
						System.out.println("Thread1 release lock on resource2");
					}
					System.out.println("Thread1 release lock on resource1");
				}
			}
		});
	}
	
	private static Thread prepareThread2() {
		return new Thread(new Runnable() {
			public void run() {
				System.out.println("Thread2 trying to acquire the lock on Resource1");
				// resource lock ordering - Always obtain the resources in a correct order to prevent circular dependencies.
				// In this way threads are not wait indefinitely for the resources.
				synchronized(resource1) {
					System.out.println("Thread2 locked resource1");
					System.out.println("Thread2 processing on resource1 ");
					try {
						Thread.sleep(5000);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
					
					System.out.println("Thread2 trying to acquire the lock on Resource2");
					synchronized(resource2) {
						System.out.println("Thread2 locked resource2");
						System.out.println("Thread2 processing on resource2");
						System.out.println("Thread2 release lock on resource2");
					}
					System.out.println("Thread2 release lock on resource1");
				}
			}
		});
	}
}
