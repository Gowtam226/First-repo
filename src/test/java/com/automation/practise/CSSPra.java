package com.automation.practise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class CSSPra {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//ChromeDriver driver = new ChromeDriver();
		
		WebDriver driver = new EdgeDriver();
		
		driver.get("https://www.w3schools.com/java/#gsc.tab=0");
		
		driver.manage().window().maximize();
		//driver.findElement(By.linkText("Java Math")).click();
		//driver.findElement(By.partialLinkText("Hom")).sendKeys("Hello");
		//driver.findElement(By.partialLinkText("Hom")).clear();
		
		//writing in text box using css id same we can achieve by Name also
		//driver.findElement(By.cssSelector("#tnb-google-search-input")).sendKeys("Hello");

		//driver.findElement(By.id("#tnb-google-search-input")).sendKeys("Hi");
		
		driver.findElement(By.cssSelector("[placeholder='Search...']")).sendKeys("Java Arrays");
		
		driver.findElement(By.cssSelector("[placeholder='Search...']")).click();
		
	}

}
