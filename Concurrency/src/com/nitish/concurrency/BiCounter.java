package com.nitish.concurrency;

public class BiCounter {

	private int i = 0;
	private int j = 0;

	public int getI() {
		return i;
	}

	public int getJ() {
		return j;
	}

	synchronized void IncrementI() {

		i++;
	}

	synchronized void IncrementJ() {

		j++;
	}

}
