package com.automation.practise.TestNG;

import org.testng.annotations.Test;

public class FirstTestNG {

	
    @Test(priority=1 )
	void ZApp() {
		System.out.println("This is first");
	}
	
	 
	@Test(priority=2)
	public void LaunchApp() {
		
		System.out.println("Launch the application");
	}
	
	@Test(priority=3)
	public void Login() {
		
		System.out.println("Login into application");
	}
	
	@Test(priority=4)
	public void Logout() {
		System.out.println("Logout application");
	}
	
	
	
	

}
