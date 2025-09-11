package com.automation.selenium;

import java.lang.module.FindException;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByName;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Element {

	public static void main(String[] args) {

		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		
		driver.manage().window().maximize();
		
		
		driver.findElement(By.name("q")).sendKeys("mobiles");
		
		
		System.out.println(driver.getTitle());
		/*
		 * boolean d = driver.findElement(By.id("")).isDisplayed();
		 * System.out.println(d);
		 */
	}

}
