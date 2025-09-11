package com.automation.selenium.second;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SSL {

	public static void main(String[] args) {

		
		ChromeOptions op = new ChromeOptions();
		
		op.setAcceptInsecureCerts(true);

		ChromeDriver d = new ChromeDriver(op);
		
		d.get("https://expired.badssl.com/");
		
		d.manage().window().maximize();
		
		
		
		

	}

}
