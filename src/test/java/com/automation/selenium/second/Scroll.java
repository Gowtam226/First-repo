package com.automation.selenium.second;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.chrome.ChromeDriver;

public class Scroll {

	public static void main(String[] args) {

		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.onlineservices.nsdl.com/paam/endUserRegisterContact.html");

		driver.manage().window().maximize();
		

		JavascriptExecutor ex = driver;
	    ex.executeScript("window.scrollBy(0,900)", "");
		System.out.println(ex.executeScript("return window.pageYOffset;"));
		
		
		
		
		
	}

}
