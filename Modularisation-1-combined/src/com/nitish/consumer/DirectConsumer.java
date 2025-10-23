package com.nitish.consumer;

import java.util.List;
import java.util.logging.Logger;

import com.nitish.sorting.algorithm.BubbleSort;
import com.nitish.sorting.util.MySortingUtil;

public class DirectConsumer {

	private static Logger logger = Logger.getLogger(DirectConsumer.class.getName());

	public static void main(String[] args) {
		MySortingUtil util = new MySortingUtil();
		BubbleSort util2 = new BubbleSort();
		List<String> sorted = util2.sort(List.of("Apple", "Bat", "Ashsish"));
		logger.info("Sorted is" + sorted);

	}

}
