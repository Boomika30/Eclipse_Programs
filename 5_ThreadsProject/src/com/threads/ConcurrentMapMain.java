package com.threads;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

// ConcurrentMap : Is an interface, which is implemented by ConcurrentHashmap.Used for thread safety, instead of manual synchronization. 
// It allows multiple threads to access and modify the map concurrently.
class Concurrent implements Runnable {
	ConcurrentMap<String, Integer> map ;
	
	public Concurrent(ConcurrentMap<String, Integer> map) {
		this.map = map;
	}
	
	@Override
	public void run() {
		// Parallel execution : both thread1 and thread2 updating the marks of lavanya
		map.compute("Lavanya", (key, value) -> (value != null)? value+6 : 0);
	}
}

public class ConcurrentMapMain {
	public static void main(String[] args) {
		ConcurrentMap<String, Integer> map = new ConcurrentHashMap<String, Integer>();
		map.put("Shalini", 100);
		map.put("Lavanya", 87);
		map.put("Anu", 90);
		
		map.putIfAbsent("Jasmine", 78);
		
		// safely updating values without locks
		map.computeIfPresent("Jasmine", (key, value) -> value + 2);
		
		System.out.println(map);
		System.out.println("Shalini's marks: " + map.get("Shalini"));
		
		// Creating threads
		Thread thread1 = new Thread(new Concurrent(map));
		Thread thread2 = new Thread(new Concurrent(map));
		
		thread1.start();
		thread2.start();
		
		try {
			thread1.join();
			thread2.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		System.out.println("Lavanya's marks after updated by threads: " + map.get("Lavanya"));
	}
}
