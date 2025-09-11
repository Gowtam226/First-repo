package com.development.practicse;

public class ForLooop {

	public static void main(String[] args) {

		/*
		 * for(int i=0;i<=5;i++) { System.out.println(i); }
		 */
		
		String str = "Hello Java";
		for(int i=0;i<str.length();i++) {
			System.out.println(str.charAt(i));
		}
		
		int swap1 = 13;
		int h = 14;	
		System.out.println("before swapping a: "+swap1 + "b : "+h );
			swap1 = swap1+h;
			h = swap1 - h;
			swap1 = swap1 - h;
			System.out.println("after swapping a: "+swap1 + "b : "+h );

			
			String stt = "Monday";
			String rev = "";
			for(int i=str.length()-1;i>=0;i--) {
				rev += str.charAt(i);
			}
			System.out.println(rev);
	}
	


}
