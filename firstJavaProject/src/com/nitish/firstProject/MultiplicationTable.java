package com.nitish.firstProject;

public class MultiplicationTable {

	
	//5*2 = 10
	
	void print() {
		print(5);
//		for (int i = 1; i <= 10; i++) {
//			System.out.printf("%d * %d = %d", 5, i, 5 * i).println();
//		}
	}
	
	void print(int table) {
		print(table, 1, 15);
//		for(int i =1; i<=10; i++) {
//			System.out.printf("%d * %d = %d", table, i , table*i).println();
//		}
	}
	
	void print(int table, int from, int to) {
		for(int i =from; i<=to; i++) {
			System.out.printf("%d * %d = %d", table, i , table*i).println();
		}
	}
	

}
