package com.nitish.api.e;

import java.util.List;

public class TypeInferencesRunner {



	public static void main(String[] args) {

		var names1 = List.of("nitish", "Ravi");
		List<String> names2 = List.of("John", "Adams");

		// List<List<String>> names = List.of(names1, names2);

		var names = List.of(names1, names2);
		names.stream().forEach(System.out::println);

	}

}
