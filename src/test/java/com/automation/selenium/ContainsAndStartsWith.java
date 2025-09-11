package com.automation.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ContainsAndStartsWith {

	public static void main(String[] args) {
		
		
		ChromeDriver d = new ChromeDriver();
		d.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=479402073707849393&hvqmt=e&hvdev=c&hvdvc"
				+ "mdl=&hvlocint=&hvlocphy=1007809&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
		d.manage().window().maximize();
		
		//xpath with contains
		//d.findElement(By.xpath("//input[contains(@placeholder,'Search Amazon.in')]")).sendKeys("Dress");
		
		//d.findElement(By.xpath("//input[starts-with(@placeholder,'Search Amazon.in')]")).sendKeys("Dress");
		
		//normal element click
		//d.findElement(By.xpath("//img[@alt='boAt']")).click();
		
		//And and or condition
		d.findElement(By.xpath("//input[@id='twotabsearchtextbox' or @placeholder='Search Amazon.in']")).sendKeys("And and or condition");
		
		//it will give error 
		//d.findElement(By.xpath("//input[@id='twotabsearchtextbox' and @placeholder='Search flipkart.in']")).sendKeys("And and or condition");

		
		//d.findElement(By.xpath(""))
	}

}
