package com.Nitish.oopslevel2.interfaces;

abstract class Animal {

	abstract void bark();
}

class Dog extends Animal {

	@Override
	void bark() {
		System.out.println("Bow Bow");

	}

}

class Cat extends Animal {

	@Override
	void bark() {
		System.out.println("Meow Meow");

	}

}

public class AnimalRunner {

	public static void main(String[] args) {

		Animal[] animals = { new Cat(), new Dog() };
		for (Animal animals1 : animals) {
			animals1.bark();
		}
	}

}
