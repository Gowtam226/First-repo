package com.automation.practise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseOver {

	public static void main(String[] args) {


        ChromeDriver dd = new ChromeDriver();
		
        dd.navigate().to("https://www.browserstack.com/guide/mouse-hover-in-selenium");
		
		dd.manage().window().maximize();
		
		WebElement web = dd.findElement(By.xpath("//button[@id='products-dd-toggle']"));
		
		WebElement web1 = dd.findElement(By.xpath("//div[normalize-space()='Test websites or web apps on real browsers']"));
		
		WebElement web2 = dd.findElement(By.xpath("//div[normalize-space()='Cross-browser testing']"));
		
		Actions action = new Actions(dd);
		
		action.moveToElement(web).moveToElement(web2).click().build().perform();
		
	}

}
