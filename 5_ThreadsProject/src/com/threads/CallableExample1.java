package com.threads;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

// Callable : It can return a value and throw checked exceptions.
class CallableTask implements Callable<String> {

	@Override
	public String call() throws Exception {
		String name = "Boomika";
		// Pause for 3 seconds
		Thread.sleep(3000);
		return name;
	}
	
}
public class CallableExample1 {
	public static void main(String[] args) {
		ExecutorService service = Executors.newFixedThreadPool(2);
		// Using Generic classes we use Callable interfaces to return the values.
		// Future : It acts as a container to hold the results of the Callable task.
		// Because of 3 seconds delay, the future type did not get the result and the main thread was blocked.
	    // After 3 seconds the future type get the result and the execution of the main thread completed.
		Future<String> result = service.submit(new CallableTask());
		// cancel the task
		// boolean cancelled = result.cancel(true);
		// System.out.println("Cancelled : " + cancelled);
		// System.out.println("isCancel: " + result.isCancelled());
		
		if (!result.isCancelled()) {
			try {
				// Waiting for 4 seconds for the result
				// Waiting for 2 seconds for the result but the thread sleeps for 3 seconds, Future type doesn't get the result it throws an exception.
				System.out.println(result.get(4000, TimeUnit.MILLISECONDS));
			} catch (InterruptedException | ExecutionException | TimeoutException | CancellationException e) {
				e.printStackTrace();
			}
		}else {
			System.out.println("Task execution cancelled....");
		}
		System.out.println("Main Thread execution completed");
	}
}
