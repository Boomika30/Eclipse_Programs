package com.threads;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

// Using scheduledExcutorService : Can schedule task to run after a given delay or to execute periodically
class ScheduledTask implements Runnable {
	
	@Override
	public void run() {
		// It will keep on printing every 2 seconds(2000 milliseconds as we mentioned)
		// it will keep on printing till the time we shutdown the executor service
		System.out.println("Executing.....");
	}
}
public class ScheduledThreadPool {
	public static void main(String[] args) {
		// This interface declared some useful methods to schedule the given task.
		ScheduledExecutorService service = Executors.newScheduledThreadPool(2);
		service.scheduleAtFixedRate(new ScheduledTask(), 1000, 2000, TimeUnit.MILLISECONDS);
		
		try {
			// is used to wait for the task completion
			if (!service.awaitTermination(20000, TimeUnit.MILLISECONDS)) {
				service.shutdownNow();
			}
		} catch (InterruptedException e) {
			service.shutdownNow();
			e.printStackTrace();
		}
	}
}
