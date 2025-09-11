package com.automation.selenium;

import java.util.HashSet;
import java.util.Set;

import org.openqa.selenium.chrome.ChromeDriver;

public class ForwardBackwardRefresh {

	public static void main(String[] args) throws InterruptedException {
		
		
		
		ChromeDriver d = new ChromeDriver();
		d.navigate().to("https://www.w3schools.com/java/java_intro.asp");
	//	Thread.sleep(1000);
		d.get("https://www.flipkart.com/");
	
		System.out.println(	d.getCurrentUrl());
		d.navigate().back();
		d.navigate().forward();

		Set<String> e = d.getWindowHandles();
		System.out.println(e);
		
		
		
	}

}
