package com.automation.selenium.second;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listiencer implements ITestListener
{

	 public  void onTestStart(ITestResult result) {
		    System.out.println("In test start");
		  }
	 public  void onTestFailure(ITestResult result) {
		 System.out.println("In test failure");		  }
	 
	 public  void onTestSuccess(ITestResult result) {
		 System.out.println("In test success");
		  }
	 
	
	 public void onFinish(ITestContext context) {
		 System.out.println("In test finish");
		  }
}
