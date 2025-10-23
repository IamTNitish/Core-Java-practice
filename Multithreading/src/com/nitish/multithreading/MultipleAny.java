package com.nitish.multithreading;

import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class MultipleAny {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		ExecutorService executor = Executors.newFixedThreadPool(3);
		
		Future<String> welcomeFuture = executor.submit(new CallableTask("Nitish"));
		
		List<CallableTask> newList = List.of(new CallableTask("Nitish"), new CallableTask("Shyam"),
				new CallableTask("Sainath"));

		String invokeAll = executor.invokeAny(newList);

		System.out.println(invokeAll);

		/*
		 * for (String result : invokeAll) {
		 * 
		 * System.out.println(result.get());
		 * 
		 * }
		 */

		executor.shutdown();

	}

}
