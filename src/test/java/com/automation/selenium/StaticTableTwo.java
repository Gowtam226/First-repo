package com.automation.selenium;

import javax.xml.xpath.XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTableTwo {

	public static void main(String[] args) {


		ChromeDriver d = new ChromeDriver();
		
		d.navigate().to("https://testautomationpractice.blogspot.com/");
		
		String dd = d.findElement(By.xpath("//tr[@id='headers']//th[1]")).getText();
		
		System.out.println(dd);
		
		String er = d.findElement(By.xpath("//tr[@id='headers']//th[5]")).getText();
		System.out.println(er);
		
		

	}

}
