package com.automation.practise;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkart {

	public static void main(String[] args) {


		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		
		driver.manage().window().maximize();
		
		//driver.findElement(By.xpath("//span[contains(text(),'Fashion')]")).click();
		
		driver.findElement(By.partialLinkText("Fashion"));
		
		
		
	}

}
