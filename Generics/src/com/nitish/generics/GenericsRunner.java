package com.nitish.generics;

import java.util.ArrayList;
import java.util.List;

public class GenericsRunner {

	static <X extends List> void duplicate(X map) {
		map.addAll(map);

	}



	public static void main(String[] args) {
		MyCustomList<String> list = new MyCustomList<>();
		list.addElement("Element 1");
		// System.out.println(list);
		String value = list.get(0);
		System.out.println(value);

		MyCustomList<Integer> list2 = new MyCustomList<>();
		list2.addElement(Integer.valueOf(8));
		// System.out.println(list2);
		int number = list2.get(0);
		System.out.println(number);

		ArrayList<Integer> numbers = new ArrayList<>(List.of(1, 2, 3));
		duplicate(numbers);
		System.out.println("Duplicate" + numbers);
	}


}
