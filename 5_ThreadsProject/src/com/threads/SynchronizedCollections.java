package com.threads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//Using Synchronized collections
class SynchronizedTask implements Runnable {
	List<Integer> list = Collections.synchronizedList(new ArrayList<Integer>());
	
	@Override
	public void run() {
		for (int i = 0; i < 1000; i++) {
			list.add(i);
		}
	}
}
public class SynchronizedCollections {
	public static void main(String[] args) {
		SynchronizedTask task = new SynchronizedTask();
		Thread thread1 = new Thread(task);
		Thread thread2 = new Thread(task);
		
		thread1.start();
		thread2.start();
		
		try {
			thread1.join();
			thread2.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("Size of the list : " + task.list.size());
	}
}
