package com.nitish.enums;

public enum Season {
	WINTER(0), summer(1), SPRING(3), FALL(4);

	private int i;

	private Season(int i) {
		this.i = i;
	}

	public int getI() {
		return i;
	}

}