package com.threadsrevision;

class Task extends Thread {
	@Override
	public void run() {
		System.out.println(Thread.currentThread().getName() + " is created, using Thread class.....");
		for (int i = 0; i < 5; i++) {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(Thread.currentThread().getName() + " says Hii!!");
		}
	}
}

public class WaysToCreateThread {
	public static void main(String[] args) {
		Thread thread = new Thread(new Runnable() {
			
			@Override
			public void run() {
				System.out.println(Thread.currentThread().getName() + " is created, using Runnable Interface.....");
				for (int i = 0; i < 5; i++) {
					try {
						Thread.sleep(1200);
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					} 
					System.out.println(Thread.currentThread().getName() + " says Bye!!");
				}
			}
		});
		
		Task thread1 = new Task();
		thread.start();
		thread1.start();
	}
}
