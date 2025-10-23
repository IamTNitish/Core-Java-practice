package com.nitish.consumer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.logging.Logger;

import com.nitish.sorting.algorithm.BubbleSort;
import com.nitish.sorting.util.MySortingUtil;

public class DirectConsumer {

	private static Logger logger = Logger.getLogger(DirectConsumer.class.getName());

	public static void main(String[] args) {
		MySortingUtil util = new MySortingUtil();
		BubbleSort util2 = new BubbleSort();
		ArrayList<String> sorted = new ArrayList<>(util.sort(List.of("Apple", "Bat", "Ashsish")));
		Collections.sort(sorted);
		logger.info("Sorted is " + sorted);

	}

}
