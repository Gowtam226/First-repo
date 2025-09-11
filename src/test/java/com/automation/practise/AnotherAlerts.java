package com.automation.practise;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AnotherAlerts {

	public static void main(String[] args) {


		ChromeDriver d = new ChromeDriver();
		
		WebDriverWait wa = new WebDriverWait(d,Duration.ofSeconds(10));
		
		d.navigate().to("https://testpages.herokuapp.com/styled/alerts/alert-test.html");
		
		d.findElement(By.xpath("//input[@id='promptexample']")).click();
		
		Alert aa = wa.until(ExpectedConditions.alertIsPresent());
		
		aa.sendKeys("Right");
		
		aa.accept();
		
		
	}

}
