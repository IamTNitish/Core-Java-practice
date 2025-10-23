package com.Nitish.oopslevel2.interfaces;

public class ChessGame implements GamingConsole {

	@Override
	public void up() {
		System.out.println("Move peice up");

	}

	@Override
	public void down() {
		System.out.println("move Down");

	}

	@Override
	public void left() {
		System.out.println("move Left");

	}

	@Override
	public void right() {
		System.out.println("move right");

	}

}
