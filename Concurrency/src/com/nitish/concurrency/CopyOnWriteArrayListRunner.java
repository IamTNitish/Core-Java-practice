package com.nitish.concurrency;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopyOnWriteArrayListRunner {

	public static void main(String[] args) {
		List<String> list = new CopyOnWriteArrayList<String>();
		list.add("Add");
		list.add("Bat");

		String string = list.get(1);
		System.out.println(string);

	}

}
