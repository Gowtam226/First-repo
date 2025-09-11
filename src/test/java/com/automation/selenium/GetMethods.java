package com.automation.selenium;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class GetMethods {

	public static void main(String[] args) {
		
		
		ChromeDriver drive = new ChromeDriver();
		
		drive.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=8444221789939913131&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=1007809&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");

		drive.manage().window().maximize();
		
		System.out.println(drive.getTitle());
		
		System.out.println(drive.getCurrentUrl());
		
		//System.out.println(drive.getPageSource());
		
		String win = drive.getWindowHandle();
		System.out.println(win); //C71ECC9FCAD2D5266DBB35ED3A363674
		
		drive.findElement(By.xpath("//img[@alt='Refrigerators']")).click();

		Set <String>window= drive.getWindowHandles();
		System.out.println(window);
	}

}
