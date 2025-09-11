package com.automation.practise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePicker {

	public static void main(String[] args) {


	 ChromeDriver d = new ChromeDriver();
	 
	 d.navigate().to("https://mui.com/x/react-date-pickers/");
	 
	 d.manage().window().maximize();
	 
	 d.switchTo().frame(0);
	 //d.findElement(By.xpath("//input[@id=':R6jakpkn9l6kud6:']")).sendKeys("09/06/2026");
	 
	 String month = "05";
	 String year = "2026";
	 String day = "20";
	 
	 d.findElement(By.xpath(" //input[@id=':R6jakpkn9l6kud6:']")).click();
	

	 while(true) {

		   String dd =  d.findElement(By.xpath("//span[@id=':r3:-grid-0-label']")).getText();
           System.out.println(dd);
		
	 }
		
		
	}

}
