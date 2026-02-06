package com.threads;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class DeadLocks1 {
	Lock lockA = new ReentrantLock();
	Lock lockB = new ReentrantLock();
	
	public void workerOne() {
		lockA.lock();
		System.out.println("Worker One acquired lockA");
		try {
			Thread.sleep(300);
			lockB.lock();
			System.out.println("Worker One acquired lockB");
		} catch (InterruptedException e) {
			e.printStackTrace();
		} finally {
			lockA.unlock();
			lockB.unlock();
		}	
	}
	
	public void workerTwo() {
		lockB.lock();
		System.out.println("Worker Two acquired lockB");
		try {
			Thread.sleep(200);
			lockA.lock();
			System.out.println("Worker Two acquired lockA");
		} catch (InterruptedException e) {
			e.printStackTrace();
		} finally {
			lockA.unlock();
			lockB.unlock();
		}	
	}
}

public class DeadLocksExample {
	public static void main(String[] args) {
		DeadLocks1 locks = new DeadLocks1();
		
		Thread t1 = new Thread(new Runnable() {
			
			@Override
			public void run() {
				locks.workerOne();
			}
		}, "Worker One");
		t1.start();
		
		Thread t2 = new Thread(new Runnable() {
			
			@Override
			public void run() {
				locks.workerTwo();
			}
		}, "Worker Two");
		t2.start();
		
		// Using ThreadMx Bean finding the dead locks
		Thread threadToFindLocks = new Thread(new Runnable() {
			
			@Override
			public void run() {
				ThreadMXBean mxBean = ManagementFactory.getThreadMXBean();
				
				while(true) {
					long[] threadIds = mxBean.findDeadlockedThreads();
					if (threadIds != null) {
						System.out.println("Dead locks detected......");
						mxBean.getThreadInfo(threadIds);
						for (long threadId : threadIds) {
							System.out.println("Thread with id " + threadId + " is in deadlock.");
						}
						break;
					}
					try {
						Thread.sleep(2000);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
			}
		});
		
		threadToFindLocks.start();
	}
}
