package com.development.practicse;

public class Another {

	public static void main(String[] args) {


		String f = "LALA";
		
		String rev = new StringBuilder(f).reverse().toString();
		
		if(f.equals(rev)) {
			System.out.println(f+"is palidrome");
		}else {
			System.out.println(f +" is not a palidrome");
		}
		
		

	}

}
