package com.automation.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick {

	public static void main(String[] args) {


		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://demoqa.com/buttons");
		
	
		driver.manage().window().maximize();
		
		WebElement de = driver.findElement(By.xpath("//button[@id='doubleClickBtn']"));
		
		Actions act = new Actions(driver);
		
		//act.doubleClick(de).perform();
		
		act.contextClick(de).perform();
		
		System.out.println("Clicked succesfully ");
		
		
		
	}

}
