package com.automation.practise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HdfcLogin {
	
	
	public static void main(String args[]) throws InterruptedException {
		
		
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://practice.automationtesting.in/my-account/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("gowthamseethala@gmail.com");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Krishna@321!");

       Thread.sleep(4000);		
		
		driver.findElement(By.xpath("//input[@name='login']")).click();
		
        //Thread.sleep(4000);	
		
		driver.findElement(By.xpath("//a[normalize-space()='Account Details']")).click();
		
		driver.findElement(By.xpath("//input[@id='account_first_name']")).sendKeys("Gowtham");
		
		driver.findElement(By.xpath("//input[@id='account_last_name']")).sendKeys("Seethala");
		
		driver.findElement(By.xpath("//input[@id='account_last_name']")).sendKeys("Krishna@321!");
        
		driver.findElement(By.xpath("//input[@id='password_1']")).sendKeys("Krishna@1233#");

		driver.findElement(By.xpath("//input[@id='account_last_name']")).sendKeys("Krishna@1233#");

        driver.quit();
		
		
		
	}

}
