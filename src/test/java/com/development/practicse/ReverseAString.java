package com.development.practicse;

public class ReverseAString {

	public static void main(String[] args) {

		String n = "Nannaku Prematho";
		String rev ="";

		/*
		 * StringBuffer b = new StringBuffer(n);
		 * 
		 * System.out.println(b.reverse());
		 */
		
		
		for(int i = n.length()-1;i>=0;i--) {
			rev += n.charAt(i);
		}
		System.out.println(rev);

	}

}
