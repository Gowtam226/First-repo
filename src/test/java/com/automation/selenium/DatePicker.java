package com.automation.selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePicker {

	public static void main(String[] args) {


		ChromeDriver d = new ChromeDriver();
		
		d.navigate().to("https://jqueryui.com/datepicker/");
		
		d.manage().window().maximize();
		
		d.switchTo().frame(0);
		//d.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("23/05/2025");
		
		d.findElement(By.xpath("//input[@id='datepicker']")).click();
		
		String month = "May";
		String year = "2025";
		String day = "31";
		
		while(true) {
			
			String f = d.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String g = d.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			String h = d.findElement(By.xpath("//a[normalize-space()='20']")).getText();
			if(month.equals(f) && year.equals(g)) {
				
				break;
			}
			
			d.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
		}
		
		List<WebElement>s = d.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr/td//a"));
		
        for(WebElement gh : s) {
        	if(gh.getText().equals(day)) {
        		gh.click();
        		break;
        	}
        }
	}

}
