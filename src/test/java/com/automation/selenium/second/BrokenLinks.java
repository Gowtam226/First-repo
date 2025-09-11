package com.automation.selenium.second;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.apache.hc.core5.http.HttpConnection;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks {

	public static void main(String args[]) throws IOException {

		ChromeDriver s = new ChromeDriver();
       
		s.get("https://httpstat.us/");

		s.manage().window().maximize();

		List<WebElement> we = s.findElements(By.tagName("a"));
		try {
			 int brokencount = 0;
			for (WebElement df : we) {

				String href = df.getAttribute("href");

				if (href == null || href.isEmpty()) {
					System.out.println("No values is equal to Href");
					continue;
				}

				URL url = new URL(href); // convery Href value from string to url format
				HttpURLConnection con = (HttpURLConnection) url.openConnection(); // open connection to server
				con.connect(); // connect to connection

				if (con.getResponseCode() >= 400) {
					System.out.println("Link is not broken");
					
				} else {
					System.out.println("Link is broken ");
				}

			}

		} catch (Exception ex) {
			System.out.println("In try block ");
		}

	}

}
