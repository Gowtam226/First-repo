package com.automation.selenium.second;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class RemoveThisControlledByChrome {

	public static void main(String[] args) {


		
		
		ChromeOptions s = new ChromeOptions();
		
		s.setExperimentalOption("excludeSwitches",new String[] {"enable-automation"});
		
		ChromeDriver d = new ChromeDriver(s);
		
		d.get("https://www.flipkart.com/");
		
		d.manage().window().maximize();
		
		
		

	}

}
