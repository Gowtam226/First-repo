package com.automation.practise;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ForwardBackward {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.navigate().to("https://github.com/signup");
	
		driver.manage().window().maximize();
		
		/*
		 * driver.get("https://www.youtube.com/watch?v=zc5L1Q_voSE&t=2229s");
		 * 
		 * driver.navigate().back();
		 * 
		 * driver.navigate().forward();
		 */
		
		driver.findElement(By.xpath("//a[normalize-space()='Terms of Service']")).click();
		
		Set<String> d =driver.getWindowHandles();
		System.out.println(d);
		/*
		 * for(String de : d) { System.out.println(de); }
		 */
		
		List<String> le = new ArrayList(d);
		String first = le.get(0);
		String second = le.get(1);
		System.out.println(first);
		System.out.println(second);
		System.out.println(driver.getCurrentUrl());
		
		/*
		 * 
		 * GitHub Terms of Service - GitHub Docs
		 *Sign up to GitHub · GitHub
		 */
		/*
		 * driver.switchTo().window(second); System.out.println(driver.getTitle());
		 * 
		 * 
		 */
		
		driver.switchTo().window(second); 
		System.out.println(driver.getTitle());
		 for(String id : le) {
		 
		 String t = driver.switchTo().window(id).getTitle();
		 if(t.equals("GitHub Terms of Service - GitHub Docs")) {
		  System.out.println(",,, "+driver.getCurrentUrl()); } }
		 
	}
	

}
