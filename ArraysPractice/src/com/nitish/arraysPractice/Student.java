package com.nitish.arraysPractice;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;

public class Student {


	private ArrayList<Integer> listOfMarks = new ArrayList<Integer>();
	private String name;

	Student(String name, int... listOfMarks) {

		this.name = name;
		for (int mark : listOfMarks) {
			this.listOfMarks.add(mark);
		}

	}

	public int getNumberOfMarks() {

		int numberOfMarks = listOfMarks.size();
		return numberOfMarks;
		
	}

	public int getTotalSumOfMarks() {
		int sum = 0;
		for (int totalMarks : listOfMarks) {
			sum += totalMarks;
		}
		return sum;
	}

	public int getMaximumMarks() {

		return Collections.max(listOfMarks);

	}

	public int getMinumumMarks() {
		return Collections.min(listOfMarks);
	}

	public BigDecimal getAverageMarks() {
		int sum = getTotalSumOfMarks();
		int number = getNumberOfMarks();
		BigDecimal average = new BigDecimal(sum).divide(new BigDecimal(number), 3, RoundingMode.UP);
		return average;
	}

	@Override
	public String toString() {
		return name + listOfMarks;
	}

	public void addNewMark(int mark) {
		
	listOfMarks.add(mark);
	System.out.println("List of marks is " + listOfMarks);

	}

	public void removeMarkAtIndex(int removeMark) {
		listOfMarks.remove(removeMark);
	}

}
