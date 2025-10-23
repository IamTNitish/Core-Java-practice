package com.Nitish.oopslevel2;

public class BookRunner {

	public static void main(String[] args) {
		Books book = new Books(123, "OOPS", "Nitish");
		book.addReview(new Review(1, "Good Book", 9));
		book.addReview(new Review(2, "Not so good", 3));
		System.out.println(book);

	}

}
