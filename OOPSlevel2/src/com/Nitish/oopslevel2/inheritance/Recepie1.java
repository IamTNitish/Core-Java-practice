package com.Nitish.oopslevel2.inheritance;

public class Recepie1 extends AbstractReciepe {

	@Override
	void getReady() {
		System.out.println("Get Raw materials");
		System.out.println("Get the utensisl");

	}

	@Override
	void dotheDish() {
		System.out.println("do the dish");

	}

	@Override
	void cleanup() {
		System.out.println("Cleanup the dish");

	}

}
