package com.threads;

import java.util.concurrent.Semaphore;

//Semaphore maintains a set of permits.
public class SemaphoreExample2 {
	public static void main(String[] args) {
		Semaphore ping_semaphore = new Semaphore(1);
		// When we are having zero permits we can't acquire the permit initially but we can able to release the permit initially.
		Semaphore pong_semaphore = new Semaphore(0);
		
		Thread ping_thread = new Thread(new Runnable() {
			
			@Override
			public void run() {
				for (int i = 0; i < 5; i++) {
					try {
						ping_semaphore.acquire();
						Thread.sleep(1000);
						System.out.print("Ping, ");
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
					// pong semaphore has 0 permits so i released the pong once the ping permit acquires
					pong_semaphore.release();
				}
			}
		});
		
		Thread pong_thread = new Thread(new Runnable() {
			
			@Override
			public void run() {
				for (int i = 0; i < 5; i++) {
					try {
						pong_semaphore.acquire();
						Thread.sleep(1200);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
					System.out.print("Pong, ");
					ping_semaphore.release();
				}
			}
		});
		
		ping_thread.start();
		pong_thread.start();
	}
}
