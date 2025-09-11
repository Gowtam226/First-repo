package com.automation.interview;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkedAndPartialLinked {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		ChromeDriver drive = new ChromeDriver();
		
		drive.get("https://parabank.parasoft.com/parabank/about.htm");
		
		drive.manage().window().maximize();
		
		drive.findElement(By.partialLinkText("Forgot")).click();
		
		drive.findElement(By.linkText(""));
		
	}

}
