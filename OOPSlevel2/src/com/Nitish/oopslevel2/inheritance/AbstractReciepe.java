package com.Nitish.oopslevel2.inheritance;

public abstract class AbstractReciepe {

	public void execute() {

		getReady();
		dotheDish();
		cleanup();
	}

	abstract void getReady();

	abstract void dotheDish();

	abstract void cleanup();

}
