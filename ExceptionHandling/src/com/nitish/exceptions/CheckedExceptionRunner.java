package com.nitish.exceptions;

public class CheckedExceptionRunner {

	public static void main(String[] args) {

		someMethod2();
		try {
			someMethod();
		Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		finally {
		System.out.println("Code printed");
		}
	}

	private static void someMethod() throws InterruptedException {
		Thread.sleep(2000);

	}

	private static void someMethod2() throws NullPointerException {

	}

}
