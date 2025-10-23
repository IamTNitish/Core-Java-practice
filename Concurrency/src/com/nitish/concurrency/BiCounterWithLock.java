package com.nitish.concurrency;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BiCounterWithLock {

	Lock lockForI = new ReentrantLock();
	Lock lockForJ = new ReentrantLock();

	private int i = 0;
	private int j = 0;

	public int getI() {
		return i;
	}

	public int getJ() {
		return j;
	}

	void IncrementI() {
		lockForI.lock();
		i++;
		lockForI.unlock();
	}

	void IncrementJ() {
		lockForJ.lock();
		j++;
		lockForJ.unlock();
	}

}
