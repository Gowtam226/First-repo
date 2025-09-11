package com.automation.practise;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Select {

	
	public static void main(String args[]) throws InterruptedException {
		
		
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		List<WebElement> we = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		System.out.println(we.toString());
		/*
		 * for(WebElement wr : we) {
		 * 
		 * wr.click(); }
		 */
		/*
		 * for(int i=5;i<we.size();i++) {
		 * 
		 * we.get(i).click(); }
		 */
		
		for(int i=0;i<3;i++) {
			we.get(i).click();
		}
		
		Thread.sleep(1000);
		for(int i=0;i<we.size();i++) {
			
			if(we.get(i).isSelected()) {
				we.get(i).click();
			}
		}
	}
	
	
}
