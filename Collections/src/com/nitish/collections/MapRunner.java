package com.nitish.collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class MapRunner {

	public static void main(String[] args) {

		String str = "This is good. This is better, There is a world";
      
		HashMap<Character, Integer> characters = new HashMap<>();

		char[] chars = str.toCharArray();

		for (char character : chars) {

			/*
			 * Integer integer = characters.get(character);
			 * 
			 * if (integer == null) { characters.put(character, 1); } else {
			 * characters.put(character, integer + 1); }
			 */

			characters.put(character, characters.getOrDefault(character, 0) + 1);
		}
		System.out.println(characters);

		HashMap<String, Integer> Strings = new HashMap<>();

		String[] words = str.split(" ");

		for (String word : words) {

			Integer integer = Strings.get(word);

			if (integer == null) {
				Strings.put(word, 1);
			} else {
				Strings.put(word, integer + 1);
			}
		}
		System.out.println(Strings);

		/*
		 * List<List<Integer>> numbers = new ArrayList<>();
		 * 
		 * numbers.add(Arrays.asList(10, 20, 30)); // line 1
		 * numbers.add(Arrays.asList(5, 15)); // line 2 numbers.add(Arrays.asList(7, 14,
		 * 21, 28)); // line 3
		 * 
		 * int line = 1; int pos = 2;
		 * 
		 * for (List<Integer> number : numbers) { System.out.println(number);
		 * number.get(line - 1).get(pos-1); System.out.println(number);
		 * 
		 * }
		 */

		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();
		sc.nextLine(); // takes all the input in string
		List<List<Integer>> numbers = new ArrayList<>();

		for (int i = 0; i < n; i++) {
			String[] lineInput = sc.nextLine().split(" ");

			List<Integer> lines = new ArrayList<>();
			for (String line : lineInput) {
				lines.add(Integer.parseInt(line));
			}
			numbers.add(lines);
		}

		int queries = sc.nextInt();
		for (int i = 0; i < queries; i++) {
			int line = sc.nextInt();
			int pos = sc.nextInt();

			int number = numbers.get(line - 1).get(pos - 1);
			System.out.println(number);

		}



	}

}
