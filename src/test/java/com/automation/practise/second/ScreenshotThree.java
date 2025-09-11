package com.automation.practise.second;

import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
public class ScreenshotThree {

	public static void main(String[] args) {


		ChromeDriver d = new ChromeDriver();
		
		d.get("chrome://whats-new/");
		
		d.manage().window().maximize();
		
		TakesScreenshot as = (TakesScreenshot)d;
		
		File dd = as.getScreenshotAs(OutputType.FILE);
		
		File e = new File("C:\\Users\\gowth\\eclipse-workspace-ok\\Selenium\\WebDriverMavenProject\\ScreenshotOne\\success.png");
		
		dd.renameTo(e);
		
		
		
		

	}

}
