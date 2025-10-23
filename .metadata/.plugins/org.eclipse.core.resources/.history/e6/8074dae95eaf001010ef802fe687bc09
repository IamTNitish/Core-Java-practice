package com.nitish.api.a;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public  class CopyOfApiRunner {

	public static void main(String[] args) {
		
		List<String> names = new CopyOnWriteArrayList<>();
		names.add("nitish");
		names.add("Santosh");
		names.add("NotAllowed");

		List<String> copyOfNames = List.copyOf(names);

		doNotChange(copyOfNames);

		System.out.println(copyOfNames);


	}

	private static void doNotChange(List<String> names) {
		// names.add("NotAllowed");

	}

}
