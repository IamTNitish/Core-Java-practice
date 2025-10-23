package com.nitish.functionalProgramming;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FNumberRunner {

	public static void main(String[] args) {

		List<Integer> numbers = List.of(1, 2, 4, 5, 7, 6, 5, 3, 6, 3, 1, 6, 70);
		square(numbers);
		
		squareandList(numbers);

		List<String> fruit = List.of("Apple", "BANANA");
		
		fruit.stream().map(e -> e.toLowerCase()).forEach(e -> System.out.println("To lower case: " + e));

		fruit.stream().map(e -> e.length()).forEach(e -> System.out.println("Length is: " + e));
	}


	private static void square(List<Integer> numbers) {
		// numbers.stream().map(e -> e * e).forEach(e -> System.out.println(e));
		IntStream.range(0, 10).map(e -> numbers.get(e) * numbers.get(e)).forEach(e -> System.out.println(e));
	}

	private static void squareandList(List<Integer> numbers) {

		List<Integer> sqNumbers = IntStream.range(0, 10).map(e -> numbers.get(e) * numbers.get(e)).boxed()
				.collect(Collectors.toList());

		System.out.println(sqNumbers);

	}

}
