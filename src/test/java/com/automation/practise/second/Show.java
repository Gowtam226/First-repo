package com.automation.practise.second;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Show {

	public static void main(String[] args) {

		WebDriver d = new ChromeDriver();

		d.get("https://www.sbicard.com/");

		d.manage().window().maximize();
		
		d.findElement(By.xpath("// div[@class='site-name']//a[@title='SBI Card'][1]")).click();

		
	}

}
