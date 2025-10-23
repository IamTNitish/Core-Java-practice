package com.nitish.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class DescComp implements Comparator<Student> {

	@Override
	public int compare(Student s1, Student s2) {

		return Integer.compare(s2.getId(), s1.getId());
	}

}

public class StudentsCollectionRunner {

	public static void main(String[] args) {
		List<Student> students = List.of(new Student(2, "Nitish"), new Student(1, "Rakesh"), new Student(3, "Akash"));
		System.out.println(students);

		List<Student> studentAl = new ArrayList<>(students);

		Collections.sort(studentAl);

		System.out.println("Sorted in asc order using comparable " + studentAl);

		// Collections.sort(studentAl, new DescComp());

		studentAl.sort(new DescComp());

		System.out.println("Sorted in dsc order using comparator " + studentAl);

		List<String> animals = new ArrayList<>(List.of("Apple", "Bat", "Elephant"));

		Comparator<String> lengthComparator = new Comparator<String>() {

			@Override
			public int compare(String o1, String o2) {
				// TODO Auto-generated method stub
				return Integer.compare(o1.length(), o2.length());
			}


		};
		Collections.sort(animals, lengthComparator);
		System.out.println("Sorted length wise: " + animals);

	}


}
