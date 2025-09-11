package com.automation.selenium;

import org.openqa.selenium.chrome.ChromeDriver;

public class SecondExample {

	public static void main(String[] args) {
		

		
		ChromeDriver web = new ChromeDriver();
		
		web.get("https://www.youtube.com/");
		
		String til = web.getTitle();
		System.out.println(til);
		if(til.equals("YouTube")) {
			System.out.println("Inside u tube");
		}else{
			System.out.println("out side of youtube");
		}
		try {
		
		}catch(Exception ex){
			System.out.println(ex.getMessage());
		}
		finally{
			web.quit();
		}
	}

}
