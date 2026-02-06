package com.threads;

import java.util.concurrent.Exchanger;

// Exchanger : Synchronization class, It is used to exchange the objects between two threads.
// It waits until the two separate threads call its exchange() method.
// if the another thread has not arrived, the current thread will be blocked until it arrives.
class ExchangerObject1 implements Runnable {
	Exchanger<Integer> exchanger;
	
	public ExchangerObject1(Exchanger<Integer> exchanger) {
		this.exchanger = exchanger;
	}
	
	@Override
	public void run() {
		int sendingData = 50;
		System.out.println(Thread.currentThread().getName() + " sending data : " + sendingData);
		try {
			// Waits until another thread call its exchange method.
			Integer receivedData = exchanger.exchange(sendingData);
			System.out.println(Thread.currentThread().getName() + " received data : " + receivedData);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}

class ExchangerObject2 implements Runnable {
	Exchanger<Integer> exchanger;
	
	public ExchangerObject2(Exchanger<Integer> exchanger) {
		this.exchanger = exchanger;
	}
	
	@Override
	public void run() {
		int sendingData = 100;
		try {
			Thread.sleep(2000);
			System.out.println(Thread.currentThread().getName() + " sending data : " + sendingData);
			// Waits until another thread call its exchange method.
			Integer receivedData = exchanger.exchange(sendingData);
			System.out.println(Thread.currentThread().getName() + " received data : " + receivedData);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}

public class ExchangerExample {
	public static void main(String[] args) {
		Exchanger<Integer> exchanger = new Exchanger<Integer>();
		
		Thread thread1 = new Thread(new ExchangerObject1(exchanger));
		Thread thread2 = new Thread(new ExchangerObject2(exchanger));
		
		thread1.start();
		thread2.start();
	}
}
