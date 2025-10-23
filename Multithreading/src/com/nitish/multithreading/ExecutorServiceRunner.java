package com.nitish.multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class Task extends Thread {

	private int n;

	public Task(int n) {
		this.n = n;
	}

	@Override
	public void run() {
		System.out.println("\nTask " + n + " Started");

		for (int i = n * 100; i <= n * 100 + 99; i++) {
			System.out.println(i + " ");
		}

		System.out.println("\nTask " + n + " End");

	}
}

public class ExecutorServiceRunner {

	public static void main(String[] args) {
		/* ExecutorService executors = Executors.newSingleThreadExecutor(); */
		ExecutorService executors = Executors.newFixedThreadPool(6);
		executors.execute(new Task(1));
		executors.execute(new Task(2));
		executors.execute(new Task(3));
		executors.execute(new Task(4));
		executors.execute(new Task(5));
		executors.execute(new Task(6));

	

		/*
		 * for (int i = 21; i <= 30; i++) { System.out.print(i + " ");
		 * 
		 * } System.out.print("\n Task3 done");
		 * 
		 * System.out.print("\n Main done");
		 */
		
		executors.shutdown();
 
	}

	}


