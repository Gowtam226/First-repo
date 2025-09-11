package com.automation.selenium.second;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HeadLess {

	public static void main(String[] args) {

		
		
		ChromeOptions df = new ChromeOptions();
		
		df.addArguments("--headless=new");
		
		ChromeDriver d = new ChromeDriver(df);

		d.get("https://www.flipkart.com/");

		d.manage().window().maximize();

		String s = d.getTitle();

		System.out.println(d.getTitle());

		if (s.equals(
				"Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!")) {
			System.out.println("Success");
		} else {
			System.out.println("Failed");
		}

	}

}
