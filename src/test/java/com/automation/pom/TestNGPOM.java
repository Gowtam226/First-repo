package com.automation.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestNGPOM {

	WebDriver driver;
	@BeforeClass
	public void launchURL() throws InterruptedException {
		
		driver = new ChromeDriver();
		
		driver.get("https://practice.automationtesting.in/my-account/");
		
		driver.manage().window().maximize();
		
	}
	@Test 
	public void giveUsername() {
		
		NonPageFactory d = new NonPageFactory(driver);
		
		d.setUsername("gowthamseethala@gmail.com");
		d.setPassword("Krishna@321!");
		d.clickOnLogin();
		
	}
	
	@AfterClass 
	public void logout() throws InterruptedException {
		
		Thread.sleep(4000);
		driver.quit();
	}
	
}
