package com.automation.selenium.second;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.bidi.module.Input;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptexecutor {

	public static void main(String[] args) {


		ChromeDriver drive = new ChromeDriver();
		 
        drive.navigate().to("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=5358191588730082386&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9147599&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
	 	
		drive.manage().window().maximize();
		
		WebElement xpath =drive.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		
		JavascriptExecutor jd = drive;
		
		jd.executeScript("argument[0].setAttribute('value','Selenium')", xpath);
		
		
	}

}
