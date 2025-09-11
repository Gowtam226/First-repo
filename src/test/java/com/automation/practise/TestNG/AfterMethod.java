package com.automation.practise.TestNG;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AfterMethod {

	
	@Test
	void ok() {
		System.out.println("This is ok class");
	}
	
	
	@BeforeTest
	void notOk() {
		System.out.println("This is NotOk class ");
	}
	
	
}
