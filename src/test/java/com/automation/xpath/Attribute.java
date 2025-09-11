package com.automation.xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Attribute {

	public static void main(String[] args) {

		ChromeDriver d = new ChromeDriver();

		d.get("https://www.axisbank.com/");
		
		d.manage().window().maximize();
		
		d.findElement(By.xpath("//input[@id='search-chatInput']")).sendKeys("Hello");
		
		
	/*	//input[@id='search-chatInput' and @class='sf-searchbox']  - xpath using And same we can use for OR 

*/
	}

}
