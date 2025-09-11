package com.automation.interview;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts {

	public static void main(String[] args) throws InterruptedException {
		
		
		ChromeDriver d = new ChromeDriver();

		d.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		//d.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
		
		d.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
		Thread.sleep(3000);
		d.manage().window().maximize();
		Thread.sleep(3000);
		Alert ai = d.switchTo().alert();
		Thread.sleep(3000);
		//ai.accept();
		
		ai.dismiss();
		
		ai.sendKeys("ok");

	}

}
