package com.automation.selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropdown {

	public static void main(String[] args) {


		ChromeDriver driver = new ChromeDriver();
		
		driver.navigate().to("https://testautomationpractice.blogspot.com/");
		
		driver.manage().window().maximize();
		
		WebElement web = driver.findElement(By.xpath("//select[@id='country']"));
		
		Select ss = new Select(web);
		
		//ss.selectByVisibleText("India");  //we need to give the name which is appear 
		/* 
		 * ss.selectByIndex(0);
		 */
		
		//ss.selectByValue("france");
		
		ss.selectByIndex(5);
		
		List<WebElement> d = ss.getOptions();
		for(WebElement fg : d) {
			System.out.println(fg.getText());
		}

	}

}
