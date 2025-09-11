package com.automation.practise.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginViaTestNG {

	WebDriver driver;

	@Test(priority = 1)
	public void launchApp() {

		driver = new ChromeDriver();

		driver.get("https://the-internet.herokuapp.com/login");

		driver.manage().window().maximize();
	}

	@Test(priority = 2)
	public void checkLogo() throws InterruptedException {
		boolean d = driver.findElement(By.xpath("//h2[normalize-space()='Login Page']")).isDisplayed();
//Thread.sleep(4000);
		System.out.println(" logo status " + d);
	}

	@Test(priority = 3)
	public void LoginApp() {

		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("tomsmith");

		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("SuperSecretPassword!");
	}

	@Test(priority = 4)
	public void LogOut() throws InterruptedException {
		//Thread.sleep(4000);
		driver.quit();
	}
}
