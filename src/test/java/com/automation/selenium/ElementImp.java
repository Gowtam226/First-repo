package com.automation.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementImp {

	
	public static void main(String[] args) {
		
		ChromeDriver dd = new ChromeDriver();
		
		dd.get("https://www.amazon.in/s?i=kitchen&rh=n%3A4286640031%2Cp_90%3A20912642031%2Cp_72%3A1318476031&s=exact-aware-popularity-rank&dc&fs=true&ds=v1%3AxFPr1vR5oGvUjBMGaZq1%2FLG9sIdT%2FbXOIzk7LDapORA&_encoding=UTF8&content-id=amzn1.sym.0e092ec4-a29b-435f-ad99-69e7e7a0d5f2&pd_rd_r=f5389f7c-4f59-40e1-8e7e-433e7dcdafdf&pd_rd_w=ZjX1k&pd_rd_wg=FCQma&pf_rd_p=0e092ec4-a29b-435f-ad99-69e7e7a0d5f2&pf_rd_r=KZ58692ZH4VF7K7ZV1JH&qid=1741366291&rnid=1318475031&xpid=wLVYjey_dBIRC&ref=pd_hp_d_hero_unk");
		dd.manage().window().maximize();
		
		dd.findElement(By.xpath("//span[text()='Cleaning Supplies']")).click();
		//span[text()='Cleaning Supplies']
		
		boolean id = dd.findElement(By.xpath("//span[text()='Check each product page for other buying options. Price and other details may "
				+ "vary based on product size and colour.']")).isDisplayed();
		
		System.out.println(id);
	}
	
	
	
	
	
}
