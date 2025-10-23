package com.nitish.collections;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Stack;
import java.util.TreeMap;

public class ReviseCollectionsRunner {

	public static void main(String[] args) {

		String name = "Nitish";

		Stack<Character> pops = new Stack<>();
		
		char[] elements = name.toCharArray();
		
	
	for(char element: elements) {
		
		pops.push(element);

	}
	StringBuffer reverse = new StringBuffer();
	while (!pops.isEmpty()) {
		reverse.append(pops.pop());

	}
	System.out.println(reverse);
	
	
//students
	Map<String, List<Integer>> studentMarks = new TreeMap<>();
	
	studentMarks.put("Alice", Arrays.asList(85, 90, 78));
	studentMarks.put("Bob", Arrays.asList(70, 88, 95));
	studentMarks.put("Charlie", Arrays.asList(80, 80, 80));
	
	for (Entry<String, List<Integer>> entry : studentMarks.entrySet()) {

		String names = entry.getKey();
		List<Integer> marks = entry.getValue();
		
		double sum = 0;
		for(int mark: marks) {
			sum += mark;
		}

		double avg = 0;
		avg = sum / marks.size();
		System.out.printf("%s = %.2f\n", names, avg);

	}
	
	// Employees

	Map<String, List<String>> employeeProjects = new TreeMap<>();

	employeeProjects.put("Alice", Arrays.asList("P1", "P2"));
	employeeProjects.put("Bob", Arrays.asList("P2", "P3", "P4"));
	employeeProjects.put("Charlie", Arrays.asList("P1", "P4"));
	
	System.out.println(employeeProjects);
	
	for (Entry<String, List<String>> entry : employeeProjects.entrySet()) {

		String name1 = entry.getKey();
		List<String> projects = entry.getValue();

	}
	
	String[][]queries = {
			{"Alice","1"},
			{ "Bob", "2" }
	};
	
	for (String[] query: queries) {
		
		String name2 = query[0];
		int index = Integer.parseInt(query[1]);
		if (employeeProjects.containsKey(name2)) {
			List<String> project = employeeProjects.get(name2);
			// System.out.println(project);
			if (index >= 0 && index < project.size()) {
				System.out.println(project.get(index));
			}

		}
	}
	
	}



}
