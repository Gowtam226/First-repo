package com.automation.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NonPageFactory {
	
	 WebDriver driver;
	NonPageFactory(WebDriver driver){
		this.driver=driver;
	}
	
	By username_Loc = By.xpath("//input[@id='username']");
	By password_Loc =  By.xpath("//input[@id='password']");
	By Login_Loc = By.xpath("//input[@name='login']");
	
	
	public void setUsername(String username) {
		driver.findElement(username_Loc).sendKeys(username);
	}

	public void setPassword(String password) {
		driver.findElement(password_Loc).sendKeys(password);
	}
	
	public void clickOnLogin() {
		driver.findElement(Login_Loc).click();;
	}
	
}
