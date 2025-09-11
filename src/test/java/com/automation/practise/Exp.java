package com.automation.practise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Exp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		ChromeDriver dd = new ChromeDriver();
		
		dd.navigate().to("https://www.flipkart.com/");
		
		
		dd.manage().window().maximize();
		
		WebElement ddf = dd.findElement(By.xpath("//*[contains(@name, 'Electric Cycle')]"));

		
		System.out.println(ddf);
		
		
		
	}

}
