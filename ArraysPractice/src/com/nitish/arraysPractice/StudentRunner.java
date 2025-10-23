package com.nitish.arraysPractice;

import java.math.BigDecimal;

public class StudentRunner {

	public static void main(String[] args) {

		Student students = new Student("Nitish", 70, 93, 60);
		students.getNumberOfMarks();
		System.out.println(students.getNumberOfMarks());
		int totalSum = students.getTotalSumOfMarks();
		System.out.println("Total Sum is " + totalSum);
		int maxMark = students.getMaximumMarks();
		System.out.println("The max of all is " + maxMark);
		int minMark = students.getMinumumMarks();
		System.out.println("The min of all is " + minMark);
		BigDecimal average = students.getAverageMarks();
		System.out.println("average: " + average);


		students.addNewMark(58);
		System.out.println("Content of student " + students);

		students.removeMarkAtIndex(1);
		System.out.println("After removing content " + students);



	}

}

