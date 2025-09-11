package com.automation.practise.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertions {
	
	
	
	
	
	@Test 
	void softAssertion() {
	
		
		
		SoftAssert as = new SoftAssert();
		
		System.out.println("before soft");
		as.assertEquals(false, false);
		
		as.assertEquals(12, 13);
		
		System.out.println("After soft ");
		as.assertAll();
		
		
		
		
		
		
		
	}

}
