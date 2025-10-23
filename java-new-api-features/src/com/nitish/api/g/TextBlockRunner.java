package com.nitish.api.g;

public class TextBlockRunner {

	public static void main(String[] args) {
		String str="""
				Line 1
				"Line 2"
				Line 3
				""";

		System.out.print(str.strip().replace(" ", "*"));

	}

}
