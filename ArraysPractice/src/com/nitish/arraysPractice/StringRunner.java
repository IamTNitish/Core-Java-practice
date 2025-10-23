package com.nitish.arraysPractice;

public class StringRunner {

	public static void main(String[] args) {

		String[] daysOfWeek = { "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday" };

		String longest = "";
		for (String day : daysOfWeek) {
			int dayLength = day.length();
			int longestLength = longest.length();

			if (longestLength < dayLength) {
				longest = day;

			}

		}
		System.out.println("Day with most chars is " + longest);
		for (int i = daysOfWeek.length - 1; i >= 0; i--) {
			System.out.println(daysOfWeek[i]);
		}
	}
}
