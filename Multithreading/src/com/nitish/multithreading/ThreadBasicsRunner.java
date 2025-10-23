package com.nitish.multithreading;

class Task1 extends Thread {
	@Override
	public void run() {

		System.out.print("\n Task1 Started");
		for (int i = 1; i <= 9; i++) {

			System.out.print(i + " ");

		}
		System.out.print("\n Task1 done");
		

	}
}

class Task2 implements Runnable {

	@Override
	public void run() {
		System.out.print("\n Task2 Started");
		for (int i = 10; i <= 20; i++) {
			System.out.print(i + " ");

		}
		System.out.print("\n Task2 Done");

	}

}

public class ThreadBasicsRunner {

	public static void main(String[] args) throws InterruptedException {

		System.out.print("\n Task1 Kicked off");

		Task1 task1 = new Task1();
		task1.setPriority(10);
		task1.start();

		System.out.print("\n Task2 Kicked off");

		// Task2 task2 = new Task2();
		Thread task2 = new Thread(new Task2());
		// Thread task2 = new Thread(task2);
		task2.setPriority(8);
		task2.start();


		// join waits for the task thread to die
		task1.join();
		task2.join();

		System.out.print("\n Task3 Kicked off");

		for (int i = 21; i <= 30; i++) {
			System.out.print(i + " ");
			
		}
		System.out.print("\n Task3 done");

		System.out.print("\n Main done");
		


	}


}
