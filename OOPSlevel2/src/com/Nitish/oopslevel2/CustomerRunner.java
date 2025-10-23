package com.Nitish.oopslevel2;

public class CustomerRunner {

	public static void main(String[] args) {
		
		Address homeAddress = new Address("Chennai", "Sholinganallur", "600100");
		Address workAddress = new Address("Chennai again", "Sholinganallur", "600100");
		Customer customer = new Customer("Nitish", homeAddress);
		customer.setWorkAddress(workAddress);
		System.out.println(customer);

	}

}
