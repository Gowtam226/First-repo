package com.automation.practise;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
public class FlowAssignment {
	
	
	public static void main(String[] args) {
		
		EdgeDriver d = new EdgeDriver();
		
		d.manage().window().maximize();
		
		d.navigate().to("https://testautomationpractice.blogspot.com/");
		
		d.findElement(By.id("Wikipedia1_wikipedia-search-input")).sendKeys("Selenium");
		d.findElement(By.className("wikipedia-search-button")).click();
		List<String> e = new ArrayList();
		e.add("Selenium");
		e.add("Selenium biology");
		e.add("Selenium Java");
		System.out.println(e.size());
		for(String d1 : e) {
			
		     
			d.findElement(By.tagName(d1)).click();
			
		}
	     Set<String> we =	d.getWindowHandles();
	     List convertList = new ArrayList(we);
	     
		
	}

}
