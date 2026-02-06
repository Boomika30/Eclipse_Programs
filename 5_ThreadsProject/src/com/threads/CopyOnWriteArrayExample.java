package com.threads;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;

// CopyOnWrite Array : It is thread safe of array list. all operations are implemented by making a fresh copy of the underlying array.
class ReadingTask implements Runnable {
	List<Integer> list;
	
	public ReadingTask(List<Integer> list) {
		this.list = list;
	}
	
	@Override
	public void run() {
		while(true) {
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			// Reading the list
			System.out.println("List of elements: " + list);
		}
	}
}

class WritingTask implements Runnable {
    List<Integer> list;
	Random random;
	
	public WritingTask(List<Integer> list) {
		this.list = list;
		random = new Random();
	}
	
	@Override
	public void run() {
		while(true) {
			try {
				Thread.sleep(2500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			// Changing the array and making new copy of the array
			list.set(random.nextInt(list.size()), random.nextInt(10));
		}
	}
}

class Create {
	List<Integer> list;
	
	public Create() {
		this.list = new CopyOnWriteArrayList<Integer>();
		this.list.addAll(Arrays.asList(0,0,0,0,0,0,0,0,0,0));
	}
	
	public void create() {
		Thread thread1 = new Thread(new WritingTask(list));
		Thread thread2 = new Thread(new WritingTask(list));
		Thread thread3 = new Thread(new WritingTask(list));
		Thread thread4 = new Thread(new ReadingTask(list));
		
		thread1.start();
		thread2.start();
		thread3.start();
		thread4.start();
	}
}

public class CopyOnWriteArrayExample {
	public static void main(String[] args) {
		Create create = new Create();
		create.create();
	}
}
