package com.automation.practise.TestNG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BeforeAndAfterMethod {
	
	
	
	
	@BeforeMethod
	public void login() {
		System.out.println("Login");
	}
	
	
	@Test
	public void launch() {
		System.out.println("Launch");

	}

	
	@Test
	public void doTransfer() {
		System.out.println("Transfer");

	}
	
	
	@AfterMethod
	public void Logout() {
		System.out.println("Logout");

	}
	
}
