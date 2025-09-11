package com.automation.selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByName;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HiddenDropdown {

	public static void main(String[] args) throws InterruptedException {
		
		
		
		ChromeDriver driver = new ChromeDriver();
		
		//Thread.sleep(100);
		
		driver.navigate().to("https://jqueryui.com/selectmenu/");
		
		driver.manage().window().maximize();
		
		//driver.findElement(By.xpath("//div[@id='ui-id-3']")).click();
		
	driver.findElement(By.xpath("//iframe[@class='demo-frame']")).click();
		
		
		List<WebElement> de = driver.findElements(By.xpath("//div[@role='option']"));
		
		System.out.println(de.size());
		/*
		 * driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(
		 * "admin123");
		 * 
		 * driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		 * 
		 * driver.findElement(By.xpath(
		 * "//div[6]//div[1]//div[2]//div[1]//div[1]//div[1]"))
		 */;

	}

}
