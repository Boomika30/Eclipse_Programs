package com.threads;

public class ThreadPriority {
	public static void main(String []args) {
		// All the threads having the priority 5, is the default priority called NORM_PRIORITY.
		System.out.println(Thread.currentThread().getName());
		System.out.println(Thread.currentThread().getPriority());
		// only we can suggest to the thread scheduler, it only decides the priority, we can't control it.
		Thread.currentThread().setPriority(Thread.MAX_PRIORITY); // 10
		System.out.println(Thread.currentThread().getPriority());
		Thread.currentThread().setPriority(Thread.MIN_PRIORITY); // 1
		System.out.println(Thread.currentThread().getPriority());
	}
}
