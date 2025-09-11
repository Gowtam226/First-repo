package com.development.practicse;

public class ReverseString {

	public static void main(String[] args) {

		String d = "Hello Hell";
		String rev = "";

		for (int i = d.length() - 1; i >= 0; i--) {
			rev += d.charAt(i);
		}
		System.out.println("after rev : "+ rev);
	}

}
