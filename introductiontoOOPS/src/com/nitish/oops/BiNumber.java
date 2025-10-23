package com.nitish.oops;

public class BiNumber {

	private int a;
	private int b;

	BiNumber(int a, int b) {

		this.a = a;
		this.b = b;
	}

	public int getA() {
		return a;
	}

	public void setA(int a) {
		this.a = a;
	}

	public int getB() {
		return b;
	}

	public void setB(int b) {
		this.b = b;
	}

	public int add() {
		int result = a + b;

		return result;
	}

	public int multiply() {
		int result = a * b;
		return result;
	}

	public void doub() {
		this.a = a * 2;
		this.b = b * 2;

	}
}
