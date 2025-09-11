package com.automation.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeXpath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=8294358653944798838&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy="
				+ "1007809&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
		
		driver.manage().window().maximize();
		
		//driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("Phone");
		
		driver.findElement(By.xpath("//img[@alt='Cushion covers, bedsheets & more']")).click();
		
		
		
		
		
		
	}

}
