package com.automation.practise.TestNG;

import static org.testng.Assert.assertTrue;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Assesrations {

	
	
	@Test
	public void testAssesrations() {
		
		String h = "Hello";
		String f = "";
		if(h.equals(f)) {
			System.out.println("OK dude");           //it will throw as true 
			Assert.assertTrue(true);
		}else {
			System.out.println("Not ok dude");
			Assert.assertFalse(false);                         //it will throw as false 
		}
		
		
	}
	
	
	
	
	
	
}
