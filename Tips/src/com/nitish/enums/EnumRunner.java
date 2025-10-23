package com.nitish.enums;

import java.util.Arrays;



public class EnumRunner {

	public static void main(String[] args) {
		Season season = Season.WINTER;

		Season season1 = Season.valueOf("summer");
		System.out.println(season1.ordinal());
		System.out.println(season1.getI());

		System.out.println(Arrays.toString(Season.values()));


	}


}
