package com.automation.practise;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assingment {

	public static void main(String[] args) {
		
		
		ChromeDriver driver = new ChromeDriver();

		driver.get("https://www.w3schools.com/java/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.linkText("Java Intro")).click();
		
		

	}

}
