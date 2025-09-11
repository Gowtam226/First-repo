package com.automation.practise;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DifferentDrop {

	public static void main(String[] args) {


		ChromeDriver dd = new ChromeDriver();
		
        dd.navigate().to("https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/");
		
		dd.manage().window().maximize();
		
		dd.findElement(By.xpath("//select[@id='country-list']")).click();
		WebElement d = dd.findElement(By.xpath("//select[@id='country-list']"));
		
		
		Select sd = new Select(d);
		
		
		
		List<WebElement> f = sd.getOptions();
		System.out.println(f.size());
		
		for(WebElement df :f) {
			df.getText();
		
			System.out.println(df.getText());
				
		}
		
		for(WebElement ef : f) {
			String option = ef.getText();
			if(option.equals("India")) {
				ef.click();
			}
		}
	 
	   
	}

}
