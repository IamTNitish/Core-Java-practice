package com.nitish.functionalProgramming;

import java.util.List;
import java.util.function.Predicate;

public class FPNumberRunner {

	public static void main(String[] args) {
		List<Integer> numbers = List.of(2, 3, 4, 6, 7);
		
		numbers.stream().forEach(element -> System.out.println(element));
		
		// BasicSum(numbers);
		
		Predicate<? super Integer> oddPredicate = extracted();
		int sum = numbers.stream().filter(oddPredicate).reduce(0, (n1, n2) -> {
			System.out.println(n1 + " " + n2);
			return n1 + n2;
		});
		System.out.println("Sum is " + sum);

	}

	private static Predicate<? super Integer> extracted() {
		return e -> e % 2 != 0;
	}

	/*
	 * private static void BasicSum(List<Integer> numbers) { int sum = 0; for(int
	 * number: numbers) { sum += number; }
	 * 
	 * System.out.println(sum); }
	 */

}
