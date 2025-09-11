package com.automation.practise.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DepedencyMethods {
	
	
	@Test(priority=1)
	void launch() {
		System.out.println("This is launch app");
		Assert.assertTrue(true);
	
	}
	@Test(priority=2,dependsOnMethods={"launch"})
	void LoginwithUsername() {
		Assert.assertTrue(true);
		System.out.println("Login  wirth username");	
	}
	
	@Test(priority=3,dependsOnMethods= {"LoginwithUsername"})
	void doFundTransfer() {
		System.out.println("Do fund transfer");
		Assert.assertTrue(true);

	}
	@Test(priority=4)
	void Logout() {
		Assert.assertTrue(false);

		System.out.println("Logout from app ");
	}

}
