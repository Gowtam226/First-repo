package com.automation.selenium.second;

import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchToNewWindow {

	public static void main(String[] args) {

		
		ChromeDriver drive = new ChromeDriver();
 
        drive.navigate().to("https://www.youtube.com/watch?v=FtimfllNBCk&list=PPSV&t=4103s");
	 	
		drive.manage().window().maximize();
		
		drive.switchTo().newWindow(WindowType.WINDOW);
		
		drive.navigate().to("https://chat.deepseek.com/");

		

	}

}
