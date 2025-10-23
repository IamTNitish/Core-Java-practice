package com.nitish.api.c;

import java.util.List;
import java.util.function.Predicate;


public class PredicateNotRunner {

	public static boolean isEven(Integer number) {
		return number % 2 == 0;

	}

	public static void main(String[] args) {

		List<Integer> numbers = List.of(1, 2, 3, 4, 2, 6, 3);
		
		Predicate<Integer> evenNumber = n -> n % 2 == 0;
		
		// numbers.stream().filter(evenNumber.negate()).forEach(System.out::println);
		numbers.stream().filter(Predicate.not(PredicateNotRunner::isEven)).forEach(System.out::println);
	}

}
