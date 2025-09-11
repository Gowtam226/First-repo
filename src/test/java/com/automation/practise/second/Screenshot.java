package com.automation.practise.second;
import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screenshot {

	public static  void main(String[] args) {


		WebDriver d = new ChromeDriver();
		
		d.get("https://www.hotstar.com/in/shows/mahabharatham/4122#w-DialogWidget");
		
		d.manage().window().maximize();
		
		TakesScreenshot sc = (TakesScreenshot)d;
		
		File f = sc.getScreenshotAs(OutputType.FILE);
		
		File ta = new File("C:\\Users\\gowth\\eclipse-workspace-ok\\Selenium\\WebDriverMavenProject\\ScreenshotOne\\newcreenshot.png");
		
		f.renameTo(ta);
		
		
		
		
		
		
		
		
	}

}
