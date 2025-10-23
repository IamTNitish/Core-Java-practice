package com.nitish.exceptions;

import java.util.Scanner;

public class finallyRunner {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
try {
		int[] numbers = { 1, 2, 3, 4 };
		
		int number = numbers[5];




} catch (Exception e) {
	e.printStackTrace();
	}
	finally {
		System.out.println("Before scanner closed");
		if (sc != null) {
		sc.close();
		}
	}

	System.out.println("Line 20");
}
}
