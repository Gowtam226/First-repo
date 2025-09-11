package com.automation.interview;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FIndbyElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://parabank.parasoft.com/parabank/lookup.htm");

		driver.manage().window().maximize();
		
		List e = driver.findElements(By.className("login"));
		
		System.out.println(e.size());
		
		WebElement c = driver.findElement(By.xpath("//h2[text()='Customer Login']"));
		System.out.println(c);
		
	}
	

}
