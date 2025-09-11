package com.automation.selenium.second;

import java.io.File;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class ScreenExample {

	public static void main(String[] args) {

		WebDriver we = new ChromeDriver();

		we.get("https://www.youtube.com/watch?v=rOAkHQWApmI&t=3204s");

		we.manage().window().maximize();

		TakesScreenshot ts = (TakesScreenshot) we;

		// Capture screenshot as File
		File source = ts.getScreenshotAs(OutputType.FILE);

		File ff = new File(
				"C:\\Users\\gowth\\eclipse-workspace-ok\\Selenium\\WebDriverMavenProject\\Screenshot\\newpage.png");

		source.renameTo(ff); // this method copy to folder

	}

}
