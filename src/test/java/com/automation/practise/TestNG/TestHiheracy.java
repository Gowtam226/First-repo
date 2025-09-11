package com.automation.practise.TestNG;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestHiheracy {

	
	@BeforeSuite
	void testSuide() {
		System.out.println("This before suite ");
	}
	
	
	
	@AfterSuite 
	void afterSuide() {
		System.out.println("This is after suide");
	}
	
	@Test 
	void test() {
		System.out.println("This is test ");
	}
	
	@BeforeTest 
	void testOne() {
		System.out.println(" This is before test ");
	}
	
	@AfterTest 
	void testTwo() {
		System.out.println("This is after test");
	}
	
	@BeforeClass
	void beforeClass() {
		System.out.println("This is before class");
	}
	
	@AfterClass 
	void afterClass() {
		System.out.println("This is after class ");
	}
	
	
	@BeforeMethod
	void beforeMethod() {
		System.out.println("this is before method");
	}
	
	@AfterMethod 
	void aftermethod() {
		System.out.println("this is after method ");
	}
	
	
	
}
