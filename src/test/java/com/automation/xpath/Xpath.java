package com.automation.xpath;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath {

	public static void main(String[] args) {

		ChromeDriver d = new ChromeDriver();
		
		d.get("https://www.saucedemo.com/inventory.html");
		
		d.manage().window().maximize();
		
		d.findElement(By.xpath("//button[starts-with(@id,'react-burger-menu-btn')]"));
	}
}
