package com.threads;

// All the threads has its own stack memory where local variables and method call information are stored. 
// This stack is private to each thread, meaning that data within the stack is not directly visible or accessible to other threads.
public class VolatileExample {
	// When the variable is declared volatile, its value is always read from main memory not from thread's local cache.
	// without using volatile keyword
	// after using volatile keyword
	private static volatile boolean status;
	
	public static void main(String[] args) {
		
		Thread writer_thread = new Thread(new Runnable() {
			
			@Override
			public void run() {
				System.out.println(Thread.currentThread().getName() + " is processing....");
				try {
					Thread.sleep(7000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				// status is updated as true by the writer thread and it stores the value directly in the main memory because of volatile keyword.
				status = true;
				System.out.println(Thread.currentThread().getName() + " is executed.....");
			}
		}, "WriterThread");
		
		Thread reader_thread = new Thread(new Runnable() {
			
			@Override
			public void run() {
				while(!status) { 
					// here the status value is true which means status = false and !status is true.
					// So the while loop is executing infinitely. It does not break the loop because the condition is true.
					// But the writer thread updated the status value as true. But still here it shows false value for the status.
					// Invisibility occurs. We can solve this using volatile keyword.
				}
				System.out.println("The value of status is : " + status);
				System.out.println(Thread.currentThread().getName() + " is executed....");
			}
		}, "ReaderThread");
		
		writer_thread.start();
		reader_thread.start();
	}
}
