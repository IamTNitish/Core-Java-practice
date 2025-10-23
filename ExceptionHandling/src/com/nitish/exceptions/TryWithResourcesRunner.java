package com.nitish.exceptions;

import java.util.Scanner;

public class TryWithResourcesRunner {

	public static void main(String[] args) {

		try (Scanner sc = new Scanner(System.in)) {


		int[] numbers = { 1, 2, 3, 4 };
		
		int number = numbers[5];


	}


		System.out.println("Before scanner closed");


	System.out.println("Line 20");
}
}
