package com.automation.selenium.second;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ZoomInAndZoomOut {

	public static void main(String[] args) throws InterruptedException {
		

        ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");

		driver.manage().window().maximize();
		
		JavascriptExecutor ex = driver;
		
		ex.executeScript("document.body.style.zoom='30%'");
		
        Thread.sleep(5000);		

		
		
		
	}

}
