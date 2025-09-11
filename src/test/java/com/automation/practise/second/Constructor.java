package com.automation.practise.second;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Constructor {
	
	WebDriver driver;
	Constructor(WebDriver driver){
		this.driver=driver;
	}

	By IsDisplayed = By.xpath("//input[@id='username']");
	
	
	
}
