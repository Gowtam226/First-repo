package com.automation.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTable {

	public static void main(String[] args) {


		ChromeDriver driver = new ChromeDriver();
		
		driver.navigate().to("https://testautomationpractice.blogspot.com/");
		
		driver.manage().window().maximize();
		
		//int s = driver.findElements(By.xpath("//table[@id='taskTable']//tr")).size(); this xpath return the no of rows
		
		
		int s = driver.findElements(By.tagName("tr")).size();
		
		int d = driver.findElements(By.id("displayValues")).size();
		
		WebElement dd = driver.findElement(By.linkText("Dynamic Web Table"));
		
		System.out.println(s);
		
		System.out.println(d);
		
		System.out.println(dd);
		
		
		

	}

}
