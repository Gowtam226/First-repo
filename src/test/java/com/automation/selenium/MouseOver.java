package com.automation.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseOver {

	public static void main(String[] args) {


		
		ChromeDriver d = new ChromeDriver();
		
		d.get("https://testautomationpractice.blogspot.com/");
		
		d.manage().window().maximize();
		
		WebElement dd = d.findElement(By.xpath("//button[normalize-space()='Point Me']"));
		
		WebElement ddd = d.findElement(By.xpath("//a[normalize-space()='Mobiles']"));
		
		Actions act = new Actions(d);
		
		act.moveToElement(dd).moveToElement(ddd).click().build().perform();
		
		System.out.println(d.getTitle());
		
		

	}

}
