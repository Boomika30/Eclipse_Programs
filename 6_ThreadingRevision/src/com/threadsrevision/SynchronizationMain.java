package com.threadsrevision;

class Tables {
	int count = 0;
	// if thread one is accessing, other threads have to wait.
	// To avoid Race conditions.
	public synchronized void printTables(int num) {
		for (int i = 1; i <= 10; i++) {
			System.out.println(Thread.currentThread().getName() + " printing tables " + num + " x " + i + " = " + (num * i));
			count++;
		}
	}
}

class Task1 implements Runnable {
	Tables tables;
	
	public Task1(Tables tables) {
		this.tables = tables;
	}
	
	@Override
	public void run() {
		tables.printTables(5);
	}
}

class Task2 implements Runnable {
	Tables tables;
	
	public Task2(Tables tables) {
		this.tables = tables;
	}
	
	@Override
	public void run() {
		tables.printTables(6);
	}
}

class Task3 implements Runnable {
	Tables tables;
	
	public Task3(Tables tables) {
		this.tables = tables;
	}
	
	@Override
	public void run() {
		tables.printTables(7);
	}
}

public class SynchronizationMain {
	public static void main(String[] args) {
		Tables tables = new Tables() ;
		
		Thread thread1 = new Thread(new Task1(tables));
		Thread thread2 = new Thread(new Task2(tables));
		Thread thread3 = new Thread(new Task3(tables));
		
		thread1.start();
		thread2.start();
		thread3.start();
	}
}
