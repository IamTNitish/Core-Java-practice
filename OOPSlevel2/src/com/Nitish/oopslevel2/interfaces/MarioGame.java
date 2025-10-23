package com.Nitish.oopslevel2.interfaces;

public class MarioGame implements GamingConsole {

	@Override
	public void up() {
		System.out.println("JUmp");

	}

	@Override
	public void down() {
		System.out.println("Down");

	}

	@Override
	public void left() {
		System.out.println("Goes Left");

	}

	@Override
	public void right() {
		System.out.println("Goes right");

	}

}
