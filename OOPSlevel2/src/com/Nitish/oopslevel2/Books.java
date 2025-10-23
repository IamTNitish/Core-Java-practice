package com.Nitish.oopslevel2;

import java.util.ArrayList;

public class Books {

	private int id;
	private String name;
	private String author;
	private ArrayList<Review> review = new ArrayList<>();

	public Books(int id, String name, String author) {
		this.id = id;
		this.name = name;
		this.author = author;
}

public void addReview(Review review) {
	this.review.add(review);

}

@Override
public String toString() {

	return id + " " + name + " " + author + " " + review;

}

}
