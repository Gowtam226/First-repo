package com.automation.selenium;

import java.net.SocketException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class FirstExample {

	public static void main(String[] args) {
		
		
		
		WebDriver webDriver = new ChromeDriver();
		
		webDriver.get("https://www.selenium.dev/documentation/webdriver/");
		
		String h = webDriver.getTitle();
		System.out.println(h);
		if(h.equals("WebDriver | Selenium")) {
			System.out.println("Success");
		}else {
			System.out.println("Not Success");
		}
		try {
		    // Your test code here
		} catch (Exception e) {
		    System.err.println("SocketException occurred: " + e.getMessage());
		    // Handle the exception, e.g., retry the operation or log the error
		} finally {
			webDriver.quit();
		}		
	}

}
