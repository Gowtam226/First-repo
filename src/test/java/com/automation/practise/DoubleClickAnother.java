package com.automation.practise;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickAnother {

	public static void main(String[] args) {


		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.w3schools.com/jQuery/tryit.asp?filename=tryjquery_event_dblclick");
		
		driver.manage().window().maximize();
		
		driver.switchTo().frame("iframeResult");
		System.out.println("after switching iframe");
		
		WebElement ee = driver.findElement(By.xpath("//p[contains(text(),'Double-click on this paragraph.')]"));
		
		Actions ac = new Actions(driver);
		
		ac.doubleClick().perform();
		
	    Alert ai = driver.switchTo().alert();
	    
	    ai.accept();
		
		
	}

}
