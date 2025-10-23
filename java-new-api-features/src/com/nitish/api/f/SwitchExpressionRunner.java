package com.nitish.api.f;

public class SwitchExpressionRunner {

	public static String dayOfWeek(int day) {
		String dayOfWeek = switch (day) {
		case 0 ->{
			System.out.println("Hello");
			yield "Sunday";
		}
		case 1 -> "Monday";
		case 2 -> "Tuseday";
		default -> throw new IllegalArgumentException("Unexpected value: " + day);
		};

		return dayOfWeek;
	}

	public static void main(String[] args) {



	}

}
