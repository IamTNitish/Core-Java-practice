package com.nitish.api.h;

public class RecordsRunner {

	record Person(String name, String email, String number) {
		Person { // compact constructor
			// any behaviour can be added
			if (name == null) {
				throw new IllegalArgumentException("Invalid name");
			}
		}

		public String name() {
			System.out.println("This is name method");
			return name;
		}

	}

	public static void main(String[] args) {

		Person person = new Person("Nitish", ".com", "123");
		Person person1 = new Person("Nitish", ".com", "123");
		System.out.println(person.equals(person1));
		System.out.println(person.name());

	}

}
