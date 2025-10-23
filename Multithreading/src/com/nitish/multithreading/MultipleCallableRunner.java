package com.nitish.multithreading;

import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class MultipleCallableRunner {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		ExecutorService executor = Executors.newFixedThreadPool(3);
		
		// Future<String> welcomeFuture = executor.submit(new CallableTask("Nitish"));
		
		List<CallableTask> newList = List.of(new CallableTask("Nitish"), new CallableTask("Shyam"),
				new CallableTask("Sainath"));

		List<Future<String>> invokeAll = executor.invokeAll(newList);

		for (Future<String> result : invokeAll) {

			System.out.println(result.get());

		}

		executor.shutdown();

	}

}
