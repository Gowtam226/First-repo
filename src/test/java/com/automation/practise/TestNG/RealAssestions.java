package com.automation.practise.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class RealAssestions {
	
	
	
	@Test 
	public void Stringexample() {
		
		
		String h = "oko";
		String g = "hjh";
		
		if(h.equals(g)) {
			Assert.assertEquals(h, g);
			System.out.println("Ok");
		}else {
			System.out.println("Not ok ");
		}
		
		
	}

} 
