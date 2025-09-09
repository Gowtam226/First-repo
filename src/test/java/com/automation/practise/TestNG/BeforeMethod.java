package com.automation.practise.TestNG;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class BeforeMethod {

	
	
	
	@Test
	void hi() {
		System.out.println("This is hi class");
	}
	
	@AfterTest
	void hello() {
		System.out.println("This is hello class");
	}
	
}
