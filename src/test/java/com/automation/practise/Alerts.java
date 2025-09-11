package com.automation.practise;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		ChromeDriver  edge = new ChromeDriver();
		
		edge.navigate().to("https://testpages.herokuapp.com/styled/alerts/alert-test.html");
		
		edge.manage().window().maximize();
		
		/*
		 * edge.findElement(By.xpath("//input[@id='alertexamples']")).click();
		 * 
		 * Thread.sleep(1000);
		 * 
		 * Alert ai = edge.switchTo().alert();
		 * 
		 * ai.accept();
		 */
		
		/*
		 * edge.findElement(By.xpath("//input[@id='confirmexample']")).click();
		 * 
		 * Alert cd = edge.switchTo().alert(); cd.dismiss();
		 * 
		 * 
		 * edge.findElement(By.xpath("//input[@id='confirmexample']")).click();
		 * 
		 * Alert crd = edge.switchTo().alert(); crd.accept();
		 */
		
		
		edge.findElement(By.xpath("//input[@id='promptexample']")).click();
		
		Alert ai = edge.switchTo().alert();
		
		ai.sendKeys("test");
		
	}

}
