package com.automation.selenium.second;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Listiencers {

	@Test(priority=1)
	void launchApp() {
		System.out.println("App launched");
	}
	
	@Test(priority=2,dependsOnMethods= {"launchApp"})
	void addUsername() {
		System.out.println("Added user name");
		Assert.assertTrue(false);
	}
	
	@Test(priority=3)
	void searchAccount() {
		System.out.println("did search ");
	}
	@Test(priority=4)
	void logOut() {
		System.out.println("LogOut ");
	}
}
