package com.threadsrevision;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class MenuCard implements Callable<String> {
	String item;
	
	public MenuCard(String item) {
		this.item = item;
	}
	
	@Override
	public String call() throws Exception {
		System.out.println(Thread.currentThread().getName() + " is start the process of the order " + item);
		Thread.sleep(1200);
		return Thread.currentThread().getName() + " is finished the process of the order " + item;
	}	
}

public class ExecutorServiceUsingCallable {
	public static void main(String[] args) {
		ExecutorService service = Executors.newFixedThreadPool(3);
		
		Callable<String> order1 = new MenuCard("Biriyani");
		Callable<String> order2 = new MenuCard("Pasta");
		Callable<String> order3 = new MenuCard("Fried Rice");
		Callable<String> order4 = new MenuCard("PaniPoori");
		
		Future<String> result1 = service.submit(order1);
		Future<String> result2 = service.submit(order2);
		Future<String> result3 = service.submit(order3);
		Future<String> result4 = service.submit(order4);
		
		try {
			System.out.println(result1.get());
			System.out.println(result2.get());
			System.out.println(result3.get());
			System.out.println(result4.get());
		} catch (InterruptedException | ExecutionException e) {
			e.printStackTrace();
		} 	
		
		service.shutdown();
	}
}
