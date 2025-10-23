package com.nitish.oops;

public class MotorBikeRunner {

	public static void main(String[] args) {
		MotorBike ducati = new MotorBike(100);
		MotorBike honda = new MotorBike(80);
		
		System.out.println("Initial speed of ducati " + ducati.getSpeed());

		ducati.start();
		honda.start();
		
		ducati.setSpeed(100);
		System.out.println("Old SPeed of ducati " + ducati.getSpeed());
//		int ducatiSpeed = ducati.getSpeed();
//		ducatiSpeed = ducatiSpeed + 100;
//
//		System.out.println("New Speed of Ducati is " + ducatiSpeed);
//		ducati.setSpeed(ducatiSpeed);
		// honda.setSpeed(80);

		ducati.increaseSpeed(100);
		ducati.decreaseSpeed(20);
		System.out.println("New Speed of Ducati is " + ducati.getSpeed());

		System.out.println("Speed of honda is " + honda.getSpeed());


	}

}
