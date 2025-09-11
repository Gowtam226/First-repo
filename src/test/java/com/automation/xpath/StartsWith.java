package com.automation.xpath;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class StartsWith {

	public static void main(String[] args) {
		
		ChromeDriver d = new ChromeDriver();

		d.get("https://www.flipkart.com/");
		
		d.manage().window().maximize();
		
		d.findElement(By.xpath("//span[starts-with(text(),'Mobiles')]")).click();
		
	}

}
