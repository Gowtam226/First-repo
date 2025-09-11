package com.automation.selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelectAllAtOnce {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		ChromeDriver d = new ChromeDriver();
		
		d.manage().window().maximize();
		
		d.get("https://www.amazon.in/s?k=mobile+phone+under+20000&crid=1QB4XB1AF6NYS&sprefix=mobil%2Caps%2C249&ref=nb_sb_ss_ts-doa-p_2_5");
		
		WebElement today = d.findElement(By.xpath("(//i[@class='a-icon a-icon-checkbox'])[1]"));
		
		WebElement tom = d.findElement(By.xpath("(//i[@class='a-icon a-icon-checkbox'])[2]"));
		
		WebElement dayafter = d.findElement(By.xpath("(//i[@class='a-icon a-icon-checkbox'])[3]"));
		
		if(!today.isSelected()) {
			today.click();
		}
		
		/*
		 * if(!tom.isSelected()) {
		 * 
		 * tom.click(); } if(!dayafter.isSelected()) { dayafter.click(); }
		 */
		/*
		 * List<WebElement> we = d.findElements(By.
		 * xpath("//input[@class='form-check-input' and @type='radio']"));
		 * 
		 * for(WebElement wee : we) { wee.click(); }
		 */
		
		
	}

}
