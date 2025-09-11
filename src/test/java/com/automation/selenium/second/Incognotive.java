package com.automation.selenium.second;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Incognotive {

	public static void main(String[] args) {
		
		
		ChromeOptions op = new ChromeOptions();
		
		op.addArguments("--incognito");
		
		op.setExperimentalOption("excludeSwitches",new String[] {"enable-automation"});
		
		ChromeDriver d = new ChromeDriver(op);
		
		d.get("https://www.flipkart.com/");
		
		d.manage().window().maximize();
		
		
		
		
		
		}

}
