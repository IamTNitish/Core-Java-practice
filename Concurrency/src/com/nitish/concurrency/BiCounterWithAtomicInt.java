package com.nitish.concurrency;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BiCounterWithAtomicInt {

	Lock lockForI = new ReentrantLock();
	Lock lockForJ = new ReentrantLock();

	private AtomicInteger i = new AtomicInteger();
	private AtomicInteger j = new AtomicInteger();

	public int getI() {
		return i.incrementAndGet();
	}

	public int getJ() {
		return j.incrementAndGet();
	}

	void IncrementI() {
		i.incrementAndGet();
	}

	void IncrementJ() {
		j.incrementAndGet();
	}

}
