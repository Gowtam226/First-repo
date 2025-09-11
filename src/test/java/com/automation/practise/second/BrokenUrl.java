package com.automation.practise.second;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenUrl {

	public static void main(String[] args) throws IOException {

		ChromeDriver d = new ChromeDriver();
		int brokenURL = 0;
		d.get("http://www.deadlinkcity.com/");

		d.manage().window().maximize();

		List<WebElement> li = d.findElements(By.tagName("a"));
		try {
			for (WebElement w : li) {

				String f = w.getAttribute("href");

				if (f == null || f.isEmpty()) {
					System.out.println("Broken link not matched ");
					continue;
				}

				URL u = new URL(f);
				HttpURLConnection con = (HttpURLConnection) u.openConnection();
				con.connect();
				if (con.getResponseCode() >= 400) {
					System.out.println("Url is not broke");
					brokenURL++;
				} else {
					System.out.println("Url is broken");
				}
			}

		} catch (Exception e) {
			System.out.println("In exeception class ");
		}

	}

}
