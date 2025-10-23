package com.nitish.functionalProgramming;

import java.util.List;
import java.util.function.Consumer;

class Foreachs implements Consumer<String> {

	@Override
	public void accept(String t) {
		System.out.println(t);

	}


}

public class functionalProgrammingRunner {

	public static void main(String[] args) {

		List<String> list1 = List.of("Apple", "Bat", "Cat");

		List<Integer> sum = List.of(1, 2, 3);

		printwithFP(list1);

	}

	/*
	 * private static void printBasic(List<String> list) { for (String a : list) {
	 * System.out.println(a); } }
	 */

	private static void printwithFP(List<String> list) {
		list.stream().filter(element -> element.endsWith("at"))
				.forEach(new Foreachs());
	}



	/*
	 * static void sumOf(List<Integer> list) { final int sum1 = 0;
	 * list.stream().forEach(elements -> System.out.println(elements)); }
	 */
}
