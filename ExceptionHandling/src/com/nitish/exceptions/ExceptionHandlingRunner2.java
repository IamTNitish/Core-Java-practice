package com.nitish.exceptions;

public class ExceptionHandlingRunner2 {

	public static void main(String[] args) {
		method1();
		System.out.println("Main");
	}

	private static void method1() {
		method2();
		System.out.println("method1");
	}

	private static void method2() {
		try {
			/*
			 * String str = null; str.length();
			 */

			int[] i = { 1, 2 };
			int number = i[2];
		System.out.println("Method 2");
	} catch (NullPointerException e) {
		e.printStackTrace();
	}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}
