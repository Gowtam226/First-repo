package com.automation.practise;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Uk {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		ChromeDriver dd = new ChromeDriver();
		
		dd.navigate().to("https://www.flipkart.com/account/login?ret=%2F");
		
		dd.manage().window().maximize();
		
		dd.findElement(By.xpath("//input[@class='r4vIwl BV+Dqf']")).sendKeys("7981807675");
		
		dd.findElement(By.xpath("//button[normalize-space()='Request OTP']")).click();
		
		
		
		

	}

}
