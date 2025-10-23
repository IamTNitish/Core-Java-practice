package com.nitish.collections;

import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

class StringComparator implements Comparator<String> {

	@Override
	public int compare(String v1, String v2) {

		return Integer.compare(v2.length(), v1.length());
	}

}

public class QueueRunner {


	public static void main(String[] args) {
		Queue<String> queue = new PriorityQueue<>(new StringComparator());

		queue.addAll(List.of("Apple", "Zebra", "Monkey", "Cat"));


		System.out.println(queue.poll());

		String[] tasks = { "Task1", "Task2", "Task3", "Task4" };
		Queue<String> queue1 = new LinkedList<>();

		for (String task : tasks) {

			queue1.offer(task);

		}
		while (!queue1.isEmpty()) {
			String current = queue1.poll();
			System.out.println("processing " + current);
		}

	}

}
