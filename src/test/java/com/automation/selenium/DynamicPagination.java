package com.automation.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicPagination {

	public static void main(String[] args) {
		
		
		ChromeDriver d = new ChromeDriver();
		
		d.navigate().to("https://www.flipkart.com/all/~cs-zetmx7qy3d/pr?sid=j9e%2Cabm%2C8qx&collection-tab-name=Semi+Automatic+Top+Load+Washing+Machines&ctx=eyJjYXJkQ29udGV4dCI6eyJhdHRyaWJ1dGVzIjp7InZhbHVlQ2FsbG91dCI6eyJtdWx0aVZhbHVlZEF0dHJpYnV0ZSI6eyJrZXkiOiJ2YWx1ZUNhbGxvdXQiLCJpbmZlcmVuY2VUeXBlIjoiVkFMVUVfQ0FMTE9VVCIsInZhbHVlcyI6WyJCdXkgTm93Il0sInZhbHVlVHlwZSI6Ik1VTFRJX1ZBTFVFRCJ9fSwidGl0bGUiOnsibXVsdGlWYWx1ZWRBdHRyaWJ1dGUiOnsia2V5IjoidGl0bGUiLCJpbmZlcmVuY2VUeXBlIjoiVElUTEUiLCJ2YWx1ZXMiOlsiU2VtaSBBdXRvbWF0aWMgV2FzaGluZyBNYWNoaW5lcyJdLCJ2YWx1ZVR5cGUiOiJNVUxUSV9WQUxVRUQifX0sImhlcm9QaWQiOnsic2luZ2xlVmFsdWVBdHRyaWJ1dGUiOnsia2V5IjoiaGVyb1BpZCIsImluZmVyZW5jZVR5cGUiOiJQSUQiLCJ2YWx1ZSI6IldNTkdZSENQWjVZNk5CVjQiLCJ2YWx1ZVR5cGUiOiJTSU5HTEVfVkFMVUVEIn19fX19&page=2");
		
		d.manage().window().maximize();
		
		String dff =  d.findElement(By.xpath("//span[contains(text(),'Next')]")).getText();
		
		System.out.println(dff);
		
		int pageindex = Integer.parseInt(dff.substring(dff.indexOf("(")+1,dff.indexOf("NEXT")-1));
		
		
		for(int p=1;p<=6;p++) {
			d.findElement(By.xpath("//a[normalize-space()="+p+"]"));
		}

		
		 
	}

}
