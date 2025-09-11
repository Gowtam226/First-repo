package com.automation.selenium.second;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class FileUpload {
    public static void main(String[] args) {
    	
    	
    	ChromeDriver driver = new ChromeDriver();

        
        try {
            
            driver.get("https://www.file.io/"); 
            WebElement fileInput = driver.findElement(By.cssSelector("input[type='file']"));
            fileInput.click();
            String filePath = "C:\\Users\\gowth\\Documents\\Automation testing";
            fileInput.sendKeys(filePath);
            
            //Thread.sleep(3000); 
            System.out.println("File uploaded successfully!");
        } catch (Exception e) {
            System.err.println("Error during file upload: " + e.getMessage());
        } finally {
           //driver.close();
        }
    }
}