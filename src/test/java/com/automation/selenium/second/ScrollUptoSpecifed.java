package com.automation.selenium.second;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollUptoSpecifed {

	public static void main(String[] args) {


		
		
        ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://uidai.gov.in/en/");

		driver.manage().window().maximize();
		
		WebElement d = driver.findElement(By.xpath("//h2[normalize-space()='Press Release']"));
		
		JavascriptExecutor ex = driver;
		
		ex.executeScript("arguments[0].scrollIntoView();", d);
		
		System.out.println(ex.executeScript("return window.pageYOffset;"));

		
		
		
		
		
		
	}

}
