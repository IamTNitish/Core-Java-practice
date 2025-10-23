package com.nitish.functionalProgramming;

import java.util.List;

public class LamdaBTSRunner {

	public static void main(String[] args) {

		List.of(22, 33, 44, 36, 55).stream().filter(e -> e % 2 == 0).forEach(e -> System.out.println(e));

	}

}
