package com.automation.practise;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class PerformClick {

	public static void main(String[] args) {
		
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.geeksforgeeks.org/applications-of-linked-list-data-structure/");
		
		driver.findElement(By.linkText("Practice Linked List")).click();
		//driver.findElement(By.partialLinkText("Practice")).clear();
		driver.manage().window().minimize();
		System.out.println(driver.getTitle());
		
	}

}
