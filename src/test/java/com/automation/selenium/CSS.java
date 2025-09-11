package com.automation.selenium;
import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class CSS {

	public static void main(String[] args) throws MalformedURLException {
		

		ChromeDriver driver = new ChromeDriver();
		
		URL newurl = new URL("https://www.w3schools.com/java/");
		driver.navigate().to(newurl);
		//driver.get("https://www.w3schools.com/java/");
		driver.manage().window().maximize();
		
		//css with id here we need mention input# for css id but input is not a mandatory  
		//driver.findElement(By.cssSelector("#tnb-google-search-input")).sendKeys("Java");
		
		
		//driver.findElement(By.cssSelector("input.Button to search")).sendKeys("Phyton");
		
		//driver.findElement(By.linkText("Java Get Started")).click();
		
		driver.findElement(By.cssSelector("[placeholder='Search...']")).sendKeys("Phyton");
		}

}
