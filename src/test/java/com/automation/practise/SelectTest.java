package com.automation.practise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SelectTest {

	public static void main(String[] args) {

		ChromeDriver d = new ChromeDriver();

		d.navigate().to(
				"https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=17288865522201664331&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9302586&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");

		d.manage().window().maximize();

		d.findElement(By.xpath("//h2[text()='Appliances for your home | Up to 55% off']")).click();

	}

}
