package com.nitish.oops;

public class MotorBike {

	// state
	private int speed;

	// behaviour
MotorBike(int speed) {
	this.speed = speed;
}

	void start() {
		System.out.println("Bike Started");
	}

	public int getSpeed() {
		return speed;
	}

	void increaseSpeed(int value) {
		this.speed = speed + value;
	}

	void decreaseSpeed(int value) {
		setSpeed(this.speed - value);
	}

	public void setSpeed(int speed) {
		System.out.println("Speed in set speed is" + speed);

		if (speed > 0) {
		this.speed = speed;
		System.out.println("The current speed is " + this.speed);
		}
	}

}
