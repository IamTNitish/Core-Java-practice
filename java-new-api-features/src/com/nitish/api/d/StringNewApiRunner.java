package com.nitish.api.d;

public class StringNewApiRunner {

	public static void main(String[] args) {
		System.out.println("".isBlank());
		System.out.println(" LR ".strip().replace(" ", "@"));
		System.out.println(" LR ".stripLeading().replace(" ", "@"));
		System.out.println(" LR ".stripTrailing().replace(" ", "@"));
		System.out.println("Line1\nLine2\nLine3".lines());

		"Line1\nLine2\nLine3".lines().forEach(System.out::println);
		System.out.println("UPPER".transform(s -> s.concat(" Hello")));
		System.out.println("My name is %s. My age is %d".formatted("Nitish", 25));
	}

}
