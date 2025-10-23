package com.nitish.exceptions;

public class ExceptionHandlingRunner {

	public static void main(String[] args) throws NullPointerException {
		method1();
	}

	private static void method1() {
		String str = null;
		str.length();
	}

}
