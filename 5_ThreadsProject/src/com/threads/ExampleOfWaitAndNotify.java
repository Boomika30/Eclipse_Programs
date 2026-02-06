package com.threads;

// wait() and notify() methods : 
class Bag {
	static int bags = 30;
	
	public synchronized void order(int noOfBagsOrder) {
		if(noOfBagsOrder <= bags) {
			System.out.println("Order successful....");
			bags = bags - noOfBagsOrder;
			System.out.println("Remaining bags: " + bags);
		}else {
			try {
				// If a thread expecting any updation that thread should wait until the updation successful by another thread.
				System.out.println("Waiting........");
				// using wait method.
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println("Order successful after loading....");
			bags = bags - noOfBagsOrder;
			System.out.println("Remaining bags after loading: " + bags);
		}
	}
	
	public synchronized void load(int noOfBagsLoaded) {
		bags = bags + noOfBagsLoaded;
		System.out.println("Bags loaded succesfully");
		System.out.println("Available bags: " + bags);
		// after updation successful that thread should call the notify method to woke up the waiting thread.
		notify();
	}
}

class Order implements Runnable {
	//shared reference
	Bag bag;
	
	public Order(Bag bag) {
		this.bag = bag;
	}
	public void run() {
		// ordering 10 bags, but i'm having 30 bags so the if clause will execute.
		// ordering 50 bags or more than the bags i'm having, else clause will execute. The thread will wait until the bags are loaded.
		bag.order(50);
	}
}

class Load implements Runnable {
	//shared reference
	Bag bag;
	
	public Load(Bag bag) {
		this.bag = bag;
	}

	public void run() {
		try {
			Thread.sleep(30);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		bag.load(100);
	}
}

public class ExampleOfWaitAndNotify {
	public static void main(String[] args) {
		// Shared reference
		Bag bag = new Bag();
		Load load = new Load(bag);
		Order order = new Order(bag);
		
		Thread loadThread = new Thread(load);
		Thread orderThread = new Thread(order);
		
		loadThread.start();
		orderThread.start();	
	}
}
