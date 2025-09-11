package com.automation.selenium;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import javax.xml.xpath.XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class GetWebElements {

	public static void main(String[] args) throws InterruptedException {


		
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		Thread.sleep(100);
		d.get("https://www.flipkart.com/mobiles/mi~brand/pr?sid=tyy,4io&otracker=nmenu_sub_Electronics_0_Mi");
		
		
		WebElement menLink = d.findElement(By.xpath("//span[text()='TVs & Appliances']"));
		/*
		 * System.out.println(menLink); boolean s = menLink.isDisplayed();
		 * System.out.println(s);
		 */
		
		/*
		 * boolean b =
		 * d.findElement(By.xpath("//span[text()='TVs & Appliances']")).isEnabled();
		 * System.out.println(b);
		 */
	
		
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));  
	     WebElement f = d.findElement(By.xpath("//div[@title='Mi']//div[@class='XqNaEv']"));
	     f.click();
	     boolean gh = f.isSelected();
	     System.out.println(gh);
		
		 
	
		 
		

	}
	

}
