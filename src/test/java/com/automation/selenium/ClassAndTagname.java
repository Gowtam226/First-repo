package com.automation.selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassAndTagname {

	public static void main(String[] args) {

		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		
		//this is used to find the class length 
		List<WebElement> web = driver.findElements(By.className("_3ZqtNW"));
		System.out.println(web.size());
		
		//this is used to find the size of the tag
		List<WebElement> className = driver.findElements(By.tagName("div"));
		System.out.println("size is "+className.size());
		//System.out.println("size is "+className);
		
		//this is used to find the images which are mentioned on the screen 
		List<WebElement> img = driver.findElements(By.tagName("img"));
		System.out.println("size is "+img.size());
		
		//this is used to find the length of link which are present in the dev tools 
		List<WebElement> em = driver.findElements(By.tagName("a"));
		
		driver.findElement(By.linkText("Java Intro")).click();
		
		System.out.println(em.size());
		
		
	}

}
