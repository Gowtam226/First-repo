package com.automation.practise;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;


public class Scroll {

	public static void main(String[] args) {

      ChromeDriver d = new ChromeDriver();
		
      d.get("https://www.onlineservices.nsdl.com/paam/endUserRegisterContact.html");
      
		d.manage().window().maximize();
		
		JavascriptExecutor ex = d;
		
		ex.executeScript("window.scrollBy(0,800)", "");
		
		
		System.out.println(ex.executeScript("return window.PageYOffset;"));
		
		
		
		
		
		

	}

}
