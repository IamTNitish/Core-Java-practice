package com.nitish.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class CharacterRunner {

	public static void main(String[] args) {
		
		List<Character> characters = List.of('A', 'Z', 'A', 'B', 'Z', 'F', 'D');

		Set<Character> characterSort = new HashSet<>(characters);
		

		System.out.println(characterSort); // Can use TreeSet or LinkedHashSet

		List<Integer> numbers = List.of(4, 5, 2, 4, 3, 2, 1, 5);

		Set<Integer> numberSort = new TreeSet<>(numbers);

		System.out.println(numberSort);

		List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5);
		List<Integer> list2 = Arrays.asList(3, 4, 5, 6, 7);

		ArrayList<Integer> number = new ArrayList<>();
		number.addAll(list1);
		number.addAll(list2);
		System.out.println(number);

		Set<Integer> numberSorts = new LinkedHashSet<>(number);

		System.out.println("THe unique numbers are " + numberSorts);
	}
	

	
}

