package com.automation.practise;

public class OperatorTest {
	public static boolean isEven(int r) {

		if (r%2 == 0) {
			System.out.println("Number is even  " + r);
		} else {
			System.out.println("Number is odd  " + r);
		}

		return true;
	}

	public static void main(String[] args) {
		OperatorTest o = new OperatorTest();
		o.isEven(7);
	}
}
