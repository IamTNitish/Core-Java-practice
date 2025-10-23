package com.nitish.concurrency;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.LongAdder;

public class ConcurrentMapRunner {

	public static void main(String[] args) {
		
		ConcurrentMap<Character, LongAdder> occurances = new ConcurrentHashMap<>();

		String Str = "ABC ABC ABC";
		for (char chars : Str.toCharArray()) {
			occurances.computeIfAbsent(chars, ch -> new LongAdder()).increment();

			/*
			 * LongAdder longadder = occurances.get(chars);
			 * 
			 * 
			 * if (longadder == null) { longadder = new LongAdder(); }
			 * longadder.increment(); occurances.put(chars, longadder);
			 */
			System.out.println(occurances);
		}

	}

}
