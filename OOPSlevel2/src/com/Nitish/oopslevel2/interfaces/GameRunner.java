package com.Nitish.oopslevel2.interfaces;

public class GameRunner {

	public static void main(String[] args) {

		MarioGame game = new MarioGame();

		GamingConsole game1 = new ChessGame();

		game.down();
		game.up();
		game.left();
		game.right();

		game1.down();
		game1.up();
		game1.left();
		game1.right();

	}

}
