package com.automation.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PageFactorys {

	WebDriver driver;
	PageFactorys(WebDriver driver){
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@id='username']")
	WebElement username;
	
	@FindBy(xpath="//input[@id='password']")
	WebElement password;
	
	@FindBy(xpath="//input[@name='login']")
	WebElement login;
	
	public void setUsername(String usernames) {
		username.sendKeys(usernames);
	}

	public void setPassword(String passwords) {
		password.sendKeys(passwords);
	}
	
	public void clickOnLogin() {
		login.click();;
	}
}
