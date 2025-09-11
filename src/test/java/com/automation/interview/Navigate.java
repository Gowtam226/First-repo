package com.automation.interview;

import org.openqa.selenium.chrome.ChromeDriver;

public class Navigate {

	public static void main(String[] args) {

       ChromeDriver d = new ChromeDriver();
       
       d.get("https://www.flipkart.com/");
       
       
       d.manage().window().maximize();
       
       d.get("https://www.youtube.com/watch?v=A859CeMM31U");
       
       d.get("https://www.gulftalent.com/");
       
       d.navigate().back();
      System.out.println( d.getCurrentUrl());
       
      d.navigate().back();
      System.out.println( d.getCurrentUrl());
      
       d.navigate().forward();
       System.out.println( d.getCurrentUrl());
       
       d.navigate().refresh();
       System.out.println( d.getCurrentUrl());
       

	}

}
