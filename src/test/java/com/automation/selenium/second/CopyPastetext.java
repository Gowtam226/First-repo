package com.automation.selenium.second;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CopyPastetext {

	public static void main(String[] args) {


        ChromeDriver drive = new ChromeDriver();
		
		//drive.navigate().to("https://jqueryui.com/slider/#range");
		
		drive.get("https://text-compare.com/");
		
		drive.manage().window().maximize();
		
		drive.findElement(By.xpath("//textarea[@id='inputText1']")).sendKeys("Hello");
		
		Actions ac = new Actions(drive);
		ac.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
		
		ac.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();
		
		ac.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		
		ac.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).perform();



	}

}
