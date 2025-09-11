package com.automation.practise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		ChromeDriver d = new ChromeDriver();
		
		d.navigate().to("https://swisnl.github.io/jQuery-contextMenu/demo.html");
		
		d.manage().window().maximize();
		
		WebElement wen = d.findElement(By.xpath("(//span[@class='context-menu-one btn btn-neutral'])[1]"));
		
		Actions ac = new Actions(d);
		
		ac.contextClick(wen).perform();
		
		d.findElement(By.xpath(" //span[normalize-space()='Quit']")).click();
		
		d.switchTo().alert().accept();
	
		
	}

}
