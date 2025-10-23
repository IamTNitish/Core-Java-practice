package com.nitish.oops;

public class BookRunner {

	public static void main(String[] args) {

		Book artOfComputerProgramming = new Book(20);
		Book cleanCode = new Book(1000);

		artOfComputerProgramming.setCopiesOfBook(20);
		// cleanCode.setCopiesOfBook(30);

		// System.out.println("Copies of Art of computer is " +
		// artOfComputerProgramming.copiesOfBook);
		int val = artOfComputerProgramming.getCopiesOfBook();
		// System.out.println(val);

		cleanCode.increaseCopies(50);
		System.out.println("New value of clean code books are " + cleanCode.getCopiesOfBook());

		cleanCode.decreaseCopies(10);
		System.out.println("Sold copies are " + cleanCode.getCopiesOfBook());

	}

}
