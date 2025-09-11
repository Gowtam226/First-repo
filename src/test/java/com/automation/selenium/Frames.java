package com.automation.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {

	public static void main(String[] args) {


		
		ChromeDriver d = new ChromeDriver();
		
		d.navigate().to("https://ui.vision/demo/webtest/frames/");
		
		d.manage().window().maximize();
		
		try {
			Thread.sleep(100);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		WebElement dd = d.findElement(By.xpath("//frame[@src='frame_1.html']"));
		
		d.switchTo().frame(dd);
		
		dd.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("hello");

	}

}
