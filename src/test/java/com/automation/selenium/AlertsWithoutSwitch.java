package com.automation.selenium;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AlertsWithoutSwitch {

	public static void main(String[] args) {

		ChromeDriver edge = new ChromeDriver();

		WebDriverWait wait = new WebDriverWait(edge, Duration.ofSeconds(1000));
		
		
		edge.navigate().to("https://testpages.herokuapp.com/styled/alerts/alert-test.html");

		edge.manage().window().maximize();

		edge.findElement(By.xpath("//input[@id='promptexample']")).click();
		
		Alert ai =wait.until(ExpectedConditions.alertIsPresent());

		//Alert ai = edge.switchTo().alert();

		ai.sendKeys("test");

		ai.accept();

	}

}
