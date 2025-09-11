package com.automation.interview;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ContainsAndStartsWith {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");

		driver.manage().window().maximize();
		
		//driver.findElement(By.xpath("//input[contains(tittle,'Fashion')]")).click();
		
		driver.findElement(By.xpath("//img[contains(@alt,'Mobiles & Tablets')]"));
	}

}
