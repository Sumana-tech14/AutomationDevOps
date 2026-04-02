package com.CRMPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.CRMUtility.Utility;

public class HomePage {
	
	// encapsulation private data + public method
	
	private WebDriver driver;
	
	// initialize driver
	
	// Constructor
	 public HomePage(WebDriver driver) // base class driver 
	 {
		 this.driver = driver;
		 
	 } 
	
	//  data member (locator)
	 
	private By link=By.linkText("Sign In"); 
	
	// method (functionality to test)
	
	public String getAppUrl()
	{
		return driver.getCurrentUrl();
	}
	
	public String getAppTitle() 
	{
		return driver.getTitle();
	}

	public String getStatusofLink() 
	{
		Utility.getScreenshot(driver);
		driver.findElement(link).click();
		Utility.getScreenshot(driver);
		return driver.getCurrentUrl();
	}
}
