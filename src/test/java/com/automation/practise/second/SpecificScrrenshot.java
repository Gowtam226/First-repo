package com.automation.practise.second;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SpecificScrrenshot {

	public static void main(String args[]) {

		ChromeDriver d = new ChromeDriver();

		d.get("https://www.flipkart.com/");

		d.manage().window().maximize();

		WebElement as = d.findElement(By.xpath("//body[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[3]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[4]/div[1]/div[1]/div[1]/a[1]/div[1]/div[1]/div[1]/img[1]"));
		
		//TakesScreenshot as = (TakesScreenshot) d;

		File dd = as.getScreenshotAs(OutputType.FILE);

		File e = new File(
				"C:\\Users\\gowth\\eclipse-workspace-ok\\Selenium\\WebDriverMavenProject\\ScreenshotOne\\specific.png");

		dd.renameTo(e);

	}

}
