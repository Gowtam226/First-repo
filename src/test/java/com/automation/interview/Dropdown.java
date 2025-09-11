package com.automation.interview;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;




public class Dropdown {

	public static void main(String[] args) {
		
		  ChromeDriver driver = new ChromeDriver();
			
			driver.get("https://demoqa.com/select-menu");

			driver.manage().window().maximize();
			
			WebElement er = driver.findElement(By.xpath("//div[contains(text(),'Group 1, option 2')]"));
			
            Select se = new Select(er);
            
            se.selectByIndex(1);
            
            
			
			

	}

}
