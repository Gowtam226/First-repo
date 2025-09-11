package com.automation.selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts {

	public static void main(String[] args) throws InterruptedException {
	
		ChromeDriver d = new ChromeDriver();
		
		d.get("https://the-internet.herokuapp.com/javascript_alerts");

		d.manage().window().maximize();
		
		//1.clicking ok button
		/*
		 * d.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).
		 * click();
		 * 
		 * Thread.sleep(1000);
		 * 
		 * Alert sd = d.switchTo().alert(); sd.getText(); sd.accept();
		 */
		
		//2. Clicking on Ok and cancel
		
//		d.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
//		
//		Thread.sleep(1000);
//		
//		Alert s = d.switchTo().alert();
//		s.dismiss();
		
		
		//3 enter the text into alert 
		
		d.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
		
		Alert dd = d.switchTo().alert();
		dd.sendKeys("hello");
		dd.accept();
		
	}

}
