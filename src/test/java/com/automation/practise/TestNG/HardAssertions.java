package com.automation.practise.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertions {

	
	
	@Test 
	void helo() {
		
		//Assert.assertEquals(s,f);
		System.out.println("ok");
		Assert.assertNotEquals("gg", "fg");
		
		Assert.assertNotEquals(13,1678);
		
		Assert.assertEquals(12, 12);
		
		Assert.assertNotEquals(true, true);
		
		System.out.println("Last ok ");
		
		
		
	}
	
	
	
	
	
	
	
	
}
