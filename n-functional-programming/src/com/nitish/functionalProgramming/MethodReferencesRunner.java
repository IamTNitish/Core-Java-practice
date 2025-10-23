package com.nitish.functionalProgramming;

import java.util.List;

public class MethodReferencesRunner {

	public static void print(Integer number) {
		System.out.println(number);
	}

	public static boolean filt(Integer number) {
		return number % 2 == 0;
	}

	public static void main(String[] args) {
		/*
		 * List.of("Apple", "Bat", "Cat", "Dog", "Elephant").stream().map(s ->
		 * s.length()) .forEach(e -> System.out.println(e))
		 */

		/*
		 * List.of("Apple", "Bat", "Cat", "Dog", "Elephant").stream().map(s ->
		 * s.length()) .forEach(MethodReferencesRunner::print);
		 */

		/*
		 * List.of("Apple", "Bat", "Cat", "Dog",
		 * "Elephant").stream().map(String::length)
		 * .forEach(MethodReferencesRunner::print);
		 */
		
		
		Integer max = List.of(2, 4, 7, 4, 9, 8, 15).stream().filter(MethodReferencesRunner::filt)
				.max(Integer::compare).orElse(0);
		System.out.println("Max is: " + max);

		Integer max2 = List.of(2, 4, 7, 4, 9, 8, 18).stream().filter(MethodReferencesRunner::filt).max(Integer::compare)
				.orElse(0);
		System.out.println("Max is: " + max2);

	}

}
