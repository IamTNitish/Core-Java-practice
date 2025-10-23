package com.Nitish.oopslevel2;

public class FanRunner {

	public static void main(String[] args) {
		Fan fan = new Fan("Manufacturer1", 3.87, "Green");
		fan.switchOn();
		fan.setSpeed((byte) 3);
		System.out.println(fan);

		fan.switchoff();
		System.out.println("Fan is switched off " + fan);
	}

}
