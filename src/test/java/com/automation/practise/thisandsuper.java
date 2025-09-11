package com.automation.practise;

class hello{
	
	
	String h = "this";
	
	public void hi() {
		System.out.println("Normal greetings");
	}
	
}




public class thisandsuper extends hello {
	
	String h = "super";
	public void hi() {
		System.out.println(this.h);
		System.out.println(super.h);
	}
	
	public static void main(String[] args) {
		thisandsuper g = new thisandsuper();
		g.hi();
	}

}
