package com.automation.selenium.second;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Pricerangeslider {

	public static void main(String[] args) {


		ChromeDriver drive = new ChromeDriver();
		
		drive.navigate().to("https://demoqa.com/slider");
		
		drive.manage().window().maximize();
		
		WebElement we = drive.findElement(By.xpath("//input[@type='range']"));
		
		System.out.println(we.getLocation());
		
		Actions ac = new Actions(drive);

		try {
		
		}catch(Exception ex) {
		 System.out.println("This is exception"+ex.getMessage());	
		}finally {
			ac.dragAndDropBy(we, 450,522).perform();
			System.out.println(we.getLocation());
		}
		
	}

}
